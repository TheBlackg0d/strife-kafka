package com.strife.system.user.service.domain.core.event.relationship;

import com.strife.system.user.service.domain.core.entity.Relationship;
import java.time.ZonedDateTime;

public class RelationshipBlockedEvent extends RelationshipEvent {
    public RelationshipBlockedEvent(Relationship relationship, ZonedDateTime timestamp) {
        super(relationship, timestamp);
    }
}
