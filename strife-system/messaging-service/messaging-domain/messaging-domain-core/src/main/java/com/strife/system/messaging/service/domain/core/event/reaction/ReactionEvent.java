package com.strife.system.messaging.service.domain.core.event.reaction;

import com.strife.system.domain.event.DomainEvent;
import com.strife.system.messaging.service.domain.core.valueobject.MessagingId;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;

import java.time.ZonedDateTime;

public abstract class ReactionEvent implements DomainEvent<Reaction> {

    private final MessagingId messageId;

    private final Reaction reaction;

    private final ZonedDateTime createdAt;

    public ReactionEvent(MessagingId messageId, Reaction reaction, ZonedDateTime createdAt) {
        this.messageId = messageId;
        this.reaction = reaction;
        this.createdAt = createdAt;
    }

    public MessagingId getMessageId() {
        return messageId;
    }

    public Reaction getReaction() {
        return reaction;
    }

    public ZonedDateTime getOccurredOn() {
        return createdAt;
    }
}
