package com.strife.system.messaging.service.domain.core.valueobject;

import com.strife.system.messaging.service.domain.core.exception.MessageDomainException;

public class MessageContent {
    private final String content;

    public MessageContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void isValidContent() {
        if (content == null || content.isEmpty()) {
            throw new MessageDomainException("Message content cannot be null or empty");
        }
    }
}
