package com.strife.system.auth.service.application.domain.service.outbox.model;

import java.time.ZonedDateTime;
import java.util.UUID;

import lombok.Builder;

@Builder
public record AccountCreatedEventPayload(UUID accountId, String username, ZonedDateTime createdAt) {
}
