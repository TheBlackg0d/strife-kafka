package com.strife.system.user.service.application.service.dto.event;

import java.time.Instant;
import java.util.UUID;

import lombok.Builder;

@Builder
public record AccountRegisteredMessage(String eventId, UUID accountId, String username, Instant createdAt) {

}
