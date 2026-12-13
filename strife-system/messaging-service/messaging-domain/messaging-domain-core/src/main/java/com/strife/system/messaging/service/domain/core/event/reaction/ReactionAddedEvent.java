package com.strife.system.messaging.service.domain.core.event.reaction;

import com.strife.system.messaging.service.domain.core.valueobject.MessagingId;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;

import java.time.ZonedDateTime;

public class ReactionAddedEvent extends ReactionEvent {

    public ReactionAddedEvent(MessagingId messageId, Reaction reaction, ZonedDateTime createdAt) {
        super(messageId, reaction, createdAt);
    }
}
