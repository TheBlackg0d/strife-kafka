package com.strife.system.user.service.application.service.helper;

import java.time.Duration;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.outbox.OutboxStatus;
import com.strife.system.user.service.application.service.outbox.model.RelationshipChangedEventPayload;
import com.strife.system.user.service.application.service.outbox.model.UserOutboxMessage;
import com.strife.system.user.service.application.service.ports.outputs.repository.UserOutboxRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Component
@Slf4j
@AllArgsConstructor
public class UserOutboxHelper {
    public static final String RELATIONSHIP_CHANGED_EVENT_TYPE = "RelationshipChanged";

    private final UserOutboxRepository userOutboxRepository;
    private final ObjectMapper objectMapper;

    @Transactional
    public int updateOutboxStatus(UserOutboxMessage userOutboxMessage, OutboxStatus status) {

        int retryCount = status == OutboxStatus.FAILED
                ? userOutboxMessage.retryCount() + 1
                : userOutboxMessage.retryCount();

        userOutboxMessage = UserOutboxMessage.builder()
                .id(userOutboxMessage.id())
                .aggregateId(userOutboxMessage.aggregateId())
                .type(userOutboxMessage.type())
                .payload(userOutboxMessage.payload())
                .status(status)
                .createdAt(userOutboxMessage.createdAt())
                .processedAt(ZonedDateTime.now(ZoneOffset.UTC))
                .retryCount(retryCount)
                .version(userOutboxMessage.version())
                .build();

        userOutboxRepository.save(userOutboxMessage);
        return retryCount;

    }

    @Transactional
    public List<UserOutboxMessage> findMessageToSend(String type, int maxRetries, Duration baseDelay) {
        ZonedDateTime now = ZonedDateTime.now(ZoneOffset.UTC);
        return userOutboxRepository.findByTypeAndStatusInAndRetryCountLessThan(type,
                List.of(OutboxStatus.STARTED, OutboxStatus.FAILED), maxRetries).stream()
                .filter(message -> message.status() == OutboxStatus.STARTED || isRetryDue(message, baseDelay, now))
                .toList();
    }

    @Transactional
    public List<UserOutboxMessage> findByTypeAndOutboxStatus(String type, OutboxStatus status) {
        return userOutboxRepository.findByTypeAndOutBoxStatus(type, status);
    }

    @Transactional
    public void deleteOutboxMessageByTypeAndOutboxStatus(String type, OutboxStatus status) {
        userOutboxRepository.deleteByTypeAndOutboxStatus(type, status);
    }

    @Transactional
    public void saveRelationshipChangedOutboxMessage(RelationshipChangedEventPayload payload) {
        UserOutboxMessage message = UserOutboxMessage.builder()
                .id(UUID.randomUUID())
                .aggregateId(payload.relationshipId())
                .type(RELATIONSHIP_CHANGED_EVENT_TYPE)
                .payload(createPayload(payload))
                .status(OutboxStatus.STARTED)
                .createdAt(ZonedDateTime.now(ZoneOffset.UTC))
                .retryCount(0)
                .build();
        userOutboxRepository.save(message);
    }

    private String createPayload(RelationshipChangedEventPayload payload) {
        try {
            return objectMapper.writeValueAsString(payload);
        } catch (JacksonException e) {
            log.error("Could not create RelationshipChangedEventPayload object for relationship id {}",
                    payload.relationshipId());
            throw new RuntimeException("Failed to create payload", e);
        }
    }

    private boolean isRetryDue(UserOutboxMessage message, Duration baseDelay, ZonedDateTime now) {
        if (message.processedAt() == null) {
            return true;
        }
        // retryCount >= 1 for a FAILED message; cap the shift so a large maxRetries
        // can't overflow
        Duration backoff = baseDelay.multipliedBy(1L << Math.min(message.retryCount() - 1, 20));
        return !message.processedAt().plus(backoff).isAfter(now);
    }

}
