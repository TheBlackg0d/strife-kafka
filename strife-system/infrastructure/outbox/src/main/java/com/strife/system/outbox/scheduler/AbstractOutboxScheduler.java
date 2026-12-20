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
 * Publishes due outbox messages of one type, and retries FAILED ones with exponential backoff
 * until maxRetries is reached. After that the message stays FAILED in the table (the cleaner
 * never deletes it) so it can be inspected.
 *
 * A service extends it as a {@code @Component} and overrides {@link #processOutboxMessage()}
 * with its own {@code @Scheduled(fixedDelay = ...)} timing, calling {@code super.processOutboxMessage()}.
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
    private final OutboxPublisher outboxPublisher;
    private final String type;
    private final int maxRetries;
    private final Duration retryBaseDelay;

    protected AbstractOutboxScheduler(OutboxHelper outboxHelper, OutboxPublisher outboxPublisher, String type,
            int maxRetries, Duration retryBaseDelay) {
        this.outboxHelper = outboxHelper;
        this.outboxPublisher = outboxPublisher;
        this.type = type;
        this.maxRetries = maxRetries;
        this.retryBaseDelay = retryBaseDelay;
    }

    @Override
    public void processOutboxMessage() {
        List<OutboxMessage> messages = outboxHelper.findMessageToSend(type, maxRetries, retryBaseDelay);
        if (messages.isEmpty()) {
            return;
        }

        log.info("Received {} {} outbox messages with ids: {}, sending to message bus",
                messages.size(), type,
                messages.stream().map(o -> o.id().toString()).collect(Collectors.joining(",")));

        // 1. Hand every message to the producer first, so Kafka can batch them.
        Map<OutboxMessage, CompletableFuture<Void>> inFlight = new LinkedHashMap<>();

        messages.forEach(message -> {
            try {
                inFlight.put(message, outboxPublisher.publish(message));
            } catch (RuntimeException e) {
                log.error("Failed to publish message with id: {}", message.id(), e);
                updateOutboxStatus(message, OutboxStatus.FAILED);
            }
        });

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
                    message.id(), type, retryCount);
        } else if (outboxStatus == OutboxStatus.FAILED) {
            log.warn("OutboxMessage {} ({}) failed (attempt {}/{}), will retry",
                    message.id(), type, retryCount, maxRetries);
        } else {
            log.info("OutboxMessage {} ({}) is updated with outbox status: {}", message.id(), type,
                    outboxStatus.name());
        }
    }
}
