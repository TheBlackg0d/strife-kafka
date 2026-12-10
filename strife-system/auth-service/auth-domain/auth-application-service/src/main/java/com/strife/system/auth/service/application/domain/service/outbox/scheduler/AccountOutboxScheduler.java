package com.strife.system.auth.service.application.domain.service.outbox.scheduler;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.stream.Collectors;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.strife.system.auth.service.application.domain.service.config.AuthServiceConfigData;
import com.strife.system.auth.service.application.domain.service.outbox.model.AccountOutboxMessage;
import com.strife.system.auth.service.application.domain.service.ports.outputs.message.publisher.AccountCreatedMessagePublisher;
import com.strife.system.outbox.OutboxScheduler;
import com.strife.system.outbox.OutboxStatus;

import lombok.extern.slf4j.Slf4j;

/**
 * Relays STARTED account outbox messages to the message bus, and retries FAILED ones with
 * exponential backoff until auth-service.outbox-max-retries is reached. After that the message
 * stays FAILED in the table (it is never deleted by the cleaner) so it can be inspected.
 *
 * The run waits for every broker acknowledgement and records the result before it returns.
 * Combined with fixedDelay (the next run starts only after this one has finished), no message
 * is still STARTED-but-in-flight when the next run reads the table, so the scheduler never
 * re-sends a message it is already sending. Status updates also happen here, on the scheduler
 * thread, never on the Kafka producer I/O thread.
 *
 * No @Transactional on purpose: each status update commits on its own (see AccountOutboxHelper),
 * so a crash halfway through only re-sends the messages that were not yet marked.
 */
@Slf4j
@Component
public class AccountOutboxScheduler implements OutboxScheduler {

    private final AccountOutboxHelper accountOutboxHelper;

    private final AccountCreatedMessagePublisher accountCreatedMessagePublisher;

    private final int maxRetries;

    private final Duration retryBaseDelay;

    public AccountOutboxScheduler(AccountOutboxHelper accountOutboxHelper,
            AccountCreatedMessagePublisher accountCreatedMessagePublisher,
            AuthServiceConfigData authServiceConfigData) {
        this.accountOutboxHelper = accountOutboxHelper;
        this.accountCreatedMessagePublisher = accountCreatedMessagePublisher;
        this.maxRetries = authServiceConfigData.outboxMaxRetries();
        this.retryBaseDelay = Duration.ofMillis(authServiceConfigData.outboxRetryBaseDelayMs());
    }

    @Override
    @Scheduled(fixedDelayString = "${auth-service.outbox-scheduler-fixed-delay}", initialDelayString = "${auth-service.outbox-scheduler-initial-delay}")
    public void processOutboxMessage() {

        List<AccountOutboxMessage> outboxMessages = accountOutboxHelper.findMessagesToSend(
                AccountOutboxHelper.ACCOUNT_CREATED, maxRetries, retryBaseDelay);

        if (outboxMessages.isEmpty()) {
            return;
        }

        log.info("Received {} AccountOutboxMessage with ids: {}, sending to message bus!",
                outboxMessages.size(),
                outboxMessages.stream().map(outboxMessage -> outboxMessage.id().toString())
                        .collect(Collectors.joining(",")));

        // 1. Hand every message to the producer first, so Kafka can batch them.
        Map<AccountOutboxMessage, CompletableFuture<Void>> inFlight = new LinkedHashMap<>();
        for (AccountOutboxMessage outboxMessage : outboxMessages) {
            try {
                inFlight.put(outboxMessage, accountCreatedMessagePublisher.publish(outboxMessage));
            } catch (RuntimeException e) {
                log.error("Could not publish AccountOutboxMessage {}", outboxMessage.id(), e);
                updateOutboxStatus(outboxMessage, OutboxStatus.FAILED);
            }
        }

        // 2. Wait for each acknowledgement on this thread, then record the outcome.
        // join() is bounded: the producer completes every future within delivery.timeout.ms.
        inFlight.forEach((outboxMessage, ack) -> {
            try {
                ack.join();
                updateOutboxStatus(outboxMessage, OutboxStatus.COMPLETED);
            } catch (CompletionException e) {
                log.error("Delivery failed for AccountOutboxMessage {}", outboxMessage.id(), e.getCause());
                updateOutboxStatus(outboxMessage, OutboxStatus.FAILED);
            }
        });
    }

    private void updateOutboxStatus(AccountOutboxMessage accountOutboxMessage, OutboxStatus outboxStatus) {
        int retryCount = accountOutboxHelper.updateOutboxStatus(accountOutboxMessage, outboxStatus);
        if (outboxStatus == OutboxStatus.FAILED && retryCount >= maxRetries) {
            log.error("AccountOutboxMessage {} failed {} times, giving up. It stays FAILED in account_outbox.",
                    accountOutboxMessage.id(), retryCount);
        } else if (outboxStatus == OutboxStatus.FAILED) {
            log.warn("AccountOutboxMessage {} failed (attempt {}/{}), will retry",
                    accountOutboxMessage.id(), retryCount, maxRetries);
        } else {
            log.info("AccountOutboxMessage {} is updated with outbox status: {}", accountOutboxMessage.id(),
                    outboxStatus.name());
        }
    }

}
