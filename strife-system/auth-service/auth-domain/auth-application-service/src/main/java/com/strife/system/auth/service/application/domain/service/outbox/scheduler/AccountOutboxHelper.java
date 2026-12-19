package com.strife.system.auth.service.application.domain.service.outbox.scheduler;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;
import com.strife.system.outbox.OutboxStatus;
import com.strife.system.auth.service.application.domain.service.outbox.model.AccountCreatedEventPayload;
import com.strife.system.auth.service.application.domain.service.outbox.model.AccountOutboxMessage;
import com.strife.system.auth.service.application.domain.service.ports.outputs.repository.AccountOutboxRepository;

import lombok.extern.slf4j.Slf4j;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.core.JacksonException;

@Slf4j
@Component
public class AccountOutboxHelper {

    public static final String ACCOUNT_CREATED = "AccountCreated";

    private final AccountOutboxRepository accountOutboxRepository;
    private final ObjectMapper objectMapper;

    public AccountOutboxHelper(AccountOutboxRepository accountOutboxRepository, ObjectMapper objectMapper) {
        this.accountOutboxRepository = accountOutboxRepository;
        this.objectMapper = objectMapper;
    }

    /**
     * Records the outcome of a send. A FAILED outcome increments retryCount, so the
     * message is
     * picked up again later (see {@link #findMessagesToSend}) until maxRetries is
     * reached.
     *
     * @return the new retry count
     */
    @Transactional
    public int updateOutboxStatus(AccountOutboxMessage accountOutboxMessage, OutboxStatus status) {
        int retryCount = status == OutboxStatus.FAILED
                ? accountOutboxMessage.retryCount() + 1
                : accountOutboxMessage.retryCount();
        accountOutboxMessage = AccountOutboxMessage.builder()
                .id(accountOutboxMessage.id())
                .aggregateId(accountOutboxMessage.aggregateId())
                .type(accountOutboxMessage.type())
                .payload(accountOutboxMessage.payload())
                .status(status)
                .createdAt(accountOutboxMessage.createdAt())
                .processedAt(ZonedDateTime.now(ZoneOffset.UTC))
                .retryCount(retryCount)
                .version(accountOutboxMessage.version())
                .build();
        accountOutboxRepository.save(accountOutboxMessage);
        return retryCount;
    }

    /**
     * Messages to send on this run: every STARTED message, plus FAILED messages
     * that still have
     * retries left and whose backoff has elapsed. The wait before retry n is
     * baseDelay * 2^(n-1), measured from the last failure (processedAt).
     */
    @Transactional(readOnly = true)
    public List<AccountOutboxMessage> findMessagesToSend(String type, int maxRetries, Duration baseDelay) {
        ZonedDateTime now = ZonedDateTime.now(ZoneOffset.UTC);
        return accountOutboxRepository
                .findByTypeAndStatusInAndRetryCountLessThan(type,
                        List.of(OutboxStatus.STARTED, OutboxStatus.FAILED), maxRetries)
                .stream()
                .filter(message -> message.status() == OutboxStatus.STARTED
                        || isRetryDue(message, baseDelay, now))
                .toList();
    }

    private boolean isRetryDue(AccountOutboxMessage message, Duration baseDelay, ZonedDateTime now) {
        if (message.processedAt() == null) {
            return true;
        }
        // retryCount >= 1 for a FAILED message; cap the shift so a large maxRetries
        // can't overflow
        Duration backoff = baseDelay.multipliedBy(1L << Math.min(message.retryCount() - 1, 20));
        return !message.processedAt().plus(backoff).isAfter(now);
    }

    @Transactional
    public List<AccountOutboxMessage> findByTypeAndOutBoxStatus(String type, OutboxStatus status) {
        return accountOutboxRepository.findByTypeAndOutBoxStatus(type, status);
    }

    @Transactional
    void deleteByTypeAndOutboxStatus(String type, OutboxStatus status) {
        accountOutboxRepository.deleteByTypeAndOutboxStatus(type, status);
    }

    @Transactional
    public void saveAccountCreatedOutboxMessage(AccountCreatedEventPayload payload) {
        AccountOutboxMessage accountOutboxMessage = AccountOutboxMessage.builder()
                .id(UUID.randomUUID())
                .aggregateId(payload.accountId())
                .type(ACCOUNT_CREATED)
                .payload(createPayload(payload))
                .status(OutboxStatus.STARTED)
                .createdAt(ZonedDateTime.now(ZoneOffset.UTC))
                .retryCount(0)
                .build();
        accountOutboxRepository.save(accountOutboxMessage);
    }

    private String createPayload(AccountCreatedEventPayload accountCreatedEventPayload) {
        try {
            return objectMapper.writeValueAsString(accountCreatedEventPayload);
        } catch (JacksonException e) {
            log.error("Could not create AccountCreatedEventPayload object for account id: {}",
                    accountCreatedEventPayload.accountId(), e);
            throw new RuntimeException("Could not create AccountCreatedEventPayload object for account id: " +
                    accountCreatedEventPayload.accountId(), e);
        }
    }
}
