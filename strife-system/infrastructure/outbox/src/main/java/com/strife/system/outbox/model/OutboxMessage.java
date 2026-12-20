package com.strife.system.outbox.model;

import java.time.ZonedDateTime;
import java.util.UUID;

import com.strife.system.outbox.OutboxStatus;

import lombok.Builder;

@Builder
public record OutboxMessage(UUID id, UUID aggregateId, String type, String payload, OutboxStatus status,
        ZonedDateTime createdAt, ZonedDateTime processedAt, int retryCount, Long version) {

}
