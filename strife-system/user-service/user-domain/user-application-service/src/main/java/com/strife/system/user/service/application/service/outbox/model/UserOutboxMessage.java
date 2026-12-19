package com.strife.system.user.service.application.service.outbox.model;

import java.time.ZonedDateTime;
import java.util.UUID;

import com.strife.system.outbox.OutboxStatus;

import lombok.Builder;

@Builder
public record UserOutboxMessage(UUID id, UUID aggregateId, String type, String payload, OutboxStatus status,
        ZonedDateTime createdAt, ZonedDateTime processedAt, int retryCount, Long version) {

}
