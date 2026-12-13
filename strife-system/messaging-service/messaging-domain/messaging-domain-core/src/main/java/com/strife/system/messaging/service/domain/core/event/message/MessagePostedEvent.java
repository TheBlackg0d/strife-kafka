package com.strife.system.messaging.service.domain.core.event.message;

import com.strife.system.messaging.service.domain.core.entity.Message;
import java.time.ZonedDateTime;

public class MessagePostedEvent extends MessageEvent {
    public MessagePostedEvent(Message message, ZonedDateTime createdAt) {
        super(message, createdAt);
    }
}
