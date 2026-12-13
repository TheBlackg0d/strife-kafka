package com.strife.system.messaging.service.domain.core.event.message;

import com.strife.system.domain.event.DomainEvent;
import com.strife.system.messaging.service.domain.core.entity.Message;
import java.time.ZonedDateTime;

public abstract class MessageEvent implements DomainEvent<Message> {

    private final Message message;
    private final ZonedDateTime createdAt;

    public MessageEvent(Message message, ZonedDateTime createdAt) {
        this.message = message;
        this.createdAt = createdAt;
    }

    public Message getMessage() {
        return message;
    }

    public ZonedDateTime getOccurredOn() {
        return createdAt;
    }
}
