package com.strife.system.user.service.application.service.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.user.service.application.service.outbox.model.RelationshipChangedEventPayload;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipChangedEvent;

@Component
public class RelationshipDataMapper {

    public RelationshipChangedEventPayload toRelationshipChangedEventPayload(RelationshipChangedEvent event) {
        return RelationshipChangedEventPayload.builder()
                .relationshipId(event.getRelationship().getId().getValue())
                .requesterId(event.getRelationship().getRequestor().getValue())
                .receiverId(event.getRelationship().getReceiver().getValue())
                .statusInitiatorId(event.getRelationship().getStatusInitiator().getValue())
                .status(event.getRelationship().getRelationshipStatus())
                .occurredAt(event.getTimestamp())
                .build();
    }
}
