package com.strife.system.user.service.domain.core.event.relationship;

import java.time.ZonedDateTime;

import com.strife.system.user.service.domain.core.entity.Relationship;

public class RelationshipChangedEvent {
    private final Relationship relationship;

    private final ZonedDateTime timestamp;

    public RelationshipChangedEvent(Relationship relationship, ZonedDateTime timestamp) {
        this.relationship = relationship;
        this.timestamp = timestamp;
    }

    public Relationship getRelationship() {
        return relationship;
    }

    public ZonedDateTime getTimestamp() {
        return timestamp;
    }
}
