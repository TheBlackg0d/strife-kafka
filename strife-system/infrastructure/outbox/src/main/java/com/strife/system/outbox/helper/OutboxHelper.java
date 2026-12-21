package com.strife.system.outbox.helper;

import java.time.Duration;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.transaction.annotation.Transactional;

import com.strife.system.outbox.OutboxStatus;
import com.strife.system.outbox.model.OutboxMessage;
import com.strife.system.outbox.port.OutboxRepository;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

/**
 * Outbox operations shared by every service. A service extends it as a {@code @Component},
 * passing its own {@link OutboxRepository}, and adds methods that save its own event types.
 */
@Slf4j
public abstract class OutboxHelper {

    private final OutboxRepository outboxRepository;
    private final ObjectMapper objectMapper;

    protected OutboxHelper(OutboxRepository outboxRepository, ObjectMapper objectMapper) {
        this.outboxRepository = outboxRepository;
        this.objectMapper = objectMapper;
    }

    /**
     * Sets the message's status and processedAt. A FAILED status also counts one more attempt.
     *
     * @return the message's retry count after the update
     */
    @Transactional
    public int updateOutboxStatus(OutboxMessage outboxMessage, OutboxStatus status) {
        int retryCount = status == OutboxStatus.FAILED
                ? outboxMessage.retryCount() + 1
                : outboxMessage.retryCount();

        OutboxMessage updated = OutboxMessage.builder()
                .id(outboxMessage.id())
                .aggregateId(outboxMessage.aggregateId())
                .type(outboxMessage.type())
                .payload(outboxMessage.payload())
                .status(status)
                .createdAt(outboxMessage.createdAt())
                .processedAt(ZonedDateTime.now(ZoneOffset.UTC))
                .retryCount(retryCount)
                .version(outboxMessage.version())
                .build();

        outboxRepository.save(updated);
        return retryCount;
    }

    /**
     * Messages of the given types to publish now, oldest first: every STARTED one, plus FAILED
     * ones that still have retries left and whose backoff has elapsed. The wait before retry n
     * is baseDelay * 2^(n-1), measured from the last failure (processedAt).
     */
    @Transactional(readOnly = true)
    public List<OutboxMessage> findMessagesToSend(Collection<String> types, int maxRetries, Duration baseDelay) {
        ZonedDateTime now = ZonedDateTime.now(ZoneOffset.UTC);
        return outboxRepository.findByTypeInAndStatusInAndRetryCountLessThan(types,
                List.of(OutboxStatus.STARTED, OutboxStatus.FAILED), maxRetries).stream()
                .filter(message -> message.status() == OutboxStatus.STARTED || isRetryDue(message, baseDelay, now))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OutboxMessage> findByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus status) {
        return outboxRepository.findByTypeInAndOutboxStatus(types, status);
    }

    @Transactional
    public void deleteByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus status) {
        outboxRepository.deleteByTypeInAndOutboxStatus(types, status);
    }

    /**
     * Saves a new STARTED message. Call it inside the transaction that changes the aggregate.
     */
    @Transactional
    public void saveOutboxMessage(UUID aggregateId, String type, Object payload) {
        OutboxMessage message = OutboxMessage.builder()
                .id(UUID.randomUUID())
                .aggregateId(aggregateId)
                .type(type)
                .payload(createPayload(type, aggregateId, payload))
                .status(OutboxStatus.STARTED)
                .createdAt(ZonedDateTime.now(ZoneOffset.UTC))
                .retryCount(0)
                .build();
        outboxRepository.save(message);
    }

    private String createPayload(String type, UUID aggregateId, Object payload) {
        try {
            return objectMapper.writeValueAsString(payload);
        } catch (JacksonException e) {
            log.error("Could not serialize {} payload for aggregate id {}", type, aggregateId);
            throw new RuntimeException("Failed to create payload", e);
        }
    }

    private boolean isRetryDue(OutboxMessage message, Duration baseDelay, ZonedDateTime now) {
        if (message.processedAt() == null) {
            return true;
        }
        // retryCount >= 1 for a FAILED message; cap the shift so a large maxRetries can't overflow
        Duration backoff = baseDelay.multipliedBy(1L << Math.min(message.retryCount() - 1, 20));
        return !message.processedAt().plus(backoff).isAfter(now);
    }
}
