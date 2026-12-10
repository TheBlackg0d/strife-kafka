package com.strife.system.auth.service.application.domain.service.outbox.model;

import java.util.UUID;
import java.time.ZonedDateTime;
import com.strife.system.outbox.OutboxStatus;

import lombok.Builder;

@Builder
public record AccountOutboxMessage(UUID id, UUID aggregateId, String type, String payload, OutboxStatus status,
        ZonedDateTime createdAt, ZonedDateTime processedAt, int retryCount, Long version) {

}
