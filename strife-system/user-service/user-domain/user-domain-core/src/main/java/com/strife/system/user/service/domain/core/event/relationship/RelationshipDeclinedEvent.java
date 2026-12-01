package com.strife.system.user.service.domain.core.event.relationship;

import com.strife.system.user.service.domain.core.entity.Relationship;
import java.time.ZonedDateTime;

public class RelationshipDeclinedEvent extends RelationshipEvent {
    public RelationshipDeclinedEvent(Relationship relationship, ZonedDateTime timestamp) {
        super(relationship, timestamp);
    }
}
