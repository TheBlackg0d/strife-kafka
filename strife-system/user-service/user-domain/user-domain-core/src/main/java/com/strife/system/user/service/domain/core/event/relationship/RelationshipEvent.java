package com.strife.system.user.service.domain.core.event.relationship;

import com.strife.system.user.service.domain.core.entity.Relationship;
import java.time.ZonedDateTime;

public abstract class RelationshipEvent {
    private final Relationship relationship;

    private final ZonedDateTime timestamp;

    public RelationshipEvent(Relationship relationship, ZonedDateTime timestamp) {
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
