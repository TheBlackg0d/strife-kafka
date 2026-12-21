package com.strife.system.outbox.scheduler;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.stream.Collectors;

import com.strife.system.outbox.OutboxScheduler;
import com.strife.system.outbox.OutboxStatus;
import com.strife.system.outbox.helper.OutboxHelper;
import com.strife.system.outbox.model.OutboxMessage;
import com.strife.system.outbox.port.OutboxPublisher;

import lombok.extern.slf4j.Slf4j;

/**
 * Publishes due outbox messages of every type it has a publisher for, oldest first, and
 * retries FAILED ones with exponential backoff until maxRetries is reached. After that the
 * message stays FAILED in the table (the cleaner never deletes it) so it can be inspected.
 *
 * One scheduler per service: all types are read in one query ordered by createdAt, so events
 * on the same aggregate (e.g. posted, then edited) are sent in the order they were written.
 * A retry can still overtake: a FAILED message waits out its backoff while later ones go out.
 *
 * A service extends it as a {@code @Component}, passes a map of event type to publisher, and
 * overrides {@link #processOutboxMessage()} with its own {@code @Scheduled(fixedDelay = ...)}
 * timing, calling {@code super.processOutboxMessage()}.
 *
 * A run waits for every broker acknowledgement and records the result before it returns.
 * Combined with fixedDelay (the next run starts only after this one has finished), no message
 * is still STARTED-but-in-flight when the next run reads the table, so a message is never
 * re-sent while it is still being sent. Status updates also happen here, on the scheduler
 * thread, never on the Kafka producer I/O thread.
 *
 * No @Transactional on purpose: each status update commits on its own (see OutboxHelper), so a
 * crash halfway through only re-sends the messages that were not yet marked.
 */
@Slf4j
public abstract class AbstractOutboxScheduler implements OutboxScheduler {

    private final OutboxHelper outboxHelper;
    private final Map<String, OutboxPublisher> publishersByType;
    private final int maxRetries;
    private final Duration retryBaseDelay;

    /**
     * @param publishersByType event type to the publisher that sends it; only these types are read
     */
    protected AbstractOutboxScheduler(OutboxHelper outboxHelper, Map<String, OutboxPublisher> publishersByType,
            int maxRetries, Duration retryBaseDelay) {
        if (publishersByType.isEmpty()) {
            throw new IllegalArgumentException("An outbox scheduler needs at least one publisher");
        }
        this.outboxHelper = outboxHelper;
        this.publishersByType = Map.copyOf(publishersByType);
        this.maxRetries = maxRetries;
        this.retryBaseDelay = retryBaseDelay;
    }

    @Override
    public void processOutboxMessage() {
        List<OutboxMessage> messages = outboxHelper.findMessagesToSend(publishersByType.keySet(), maxRetries,
                retryBaseDelay);
        if (messages.isEmpty()) {
            return;
        }

        log.info("Received {} outbox messages with ids: {}, sending to message bus",
                messages.size(),
                messages.stream().map(o -> o.id() + " (" + o.type() + ")").collect(Collectors.joining(",")));

        // 1. Hand every message to its producer first, in createdAt order, so Kafka can batch them.
        Map<OutboxMessage, CompletableFuture<Void>> inFlight = new LinkedHashMap<>();
        for (OutboxMessage message : messages) {
            try {
                inFlight.put(message, publishersByType.get(message.type()).publish(message));
            } catch (RuntimeException e) {
                log.error("Failed to publish message with id: {}", message.id(), e);
                updateOutboxStatus(message, OutboxStatus.FAILED);
            }
        }

        // 2. Wait for each acknowledgement on this thread, then record the outcome.
        // join() is bounded: the producer completes every future within delivery.timeout.ms.
        inFlight.forEach((message, future) -> {
            try {
                future.join();
                updateOutboxStatus(message, OutboxStatus.COMPLETED);
            } catch (CompletionException e) {
                log.error("Delivery failed for message with id: {}", message.id(), e.getCause());
                updateOutboxStatus(message, OutboxStatus.FAILED);
            }
        });
    }

    private void updateOutboxStatus(OutboxMessage message, OutboxStatus outboxStatus) {
        int retryCount = outboxHelper.updateOutboxStatus(message, outboxStatus);
        if (outboxStatus == OutboxStatus.FAILED && retryCount >= maxRetries) {
            log.error("OutboxMessage {} ({}) failed {} times, giving up. It stays FAILED in the outbox table.",
                    message.id(), message.type(), retryCount);
        } else if (outboxStatus == OutboxStatus.FAILED) {
            log.warn("OutboxMessage {} ({}) failed (attempt {}/{}), will retry",
                    message.id(), message.type(), retryCount, maxRetries);
        } else {
            log.info("OutboxMessage {} ({}) is updated with outbox status: {}", message.id(), message.type(),
                    outboxStatus.name());
        }
    }
}
