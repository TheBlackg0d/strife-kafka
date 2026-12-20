package com.strife.system.messaging.service.application.service.dto.event;

import java.util.UUID;
import com.strife.system.messaging.service.domain.core.valueobject.RelationshipStatus;

import lombok.Builder;

@Builder
public record RelationshipChangedMessage(
        String eventId,
        UUID relationshipId,
        RelationshipStatus relationshipStatus,
        UUID requesterId,
        UUID receiverId) {
}