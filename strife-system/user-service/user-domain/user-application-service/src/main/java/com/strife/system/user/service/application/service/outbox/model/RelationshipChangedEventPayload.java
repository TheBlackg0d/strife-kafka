package com.strife.system.user.service.application.service.outbox.model;

import java.util.UUID;
import java.time.ZonedDateTime;

import com.strife.system.user.service.domain.core.valueobject.RelationshipStatus;

import lombok.Builder;

@Builder
public record RelationshipChangedEventPayload(
        UUID relationshipId,
        UUID requesterId,
        UUID receiverId,
        UUID statusInitiatorId,
        RelationshipStatus status,
        ZonedDateTime occurredAt) {

}
