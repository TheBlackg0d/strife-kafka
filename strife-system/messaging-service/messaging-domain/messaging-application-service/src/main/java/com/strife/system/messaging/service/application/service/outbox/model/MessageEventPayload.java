package com.strife.system.messaging.service.application.service.outbox.model;

import java.util.UUID;

import com.strife.system.messaging.service.application.service.dto.response.message.MessageMediaAttachment;
import java.time.Instant;
import java.util.List;

public record MessageEventPayload(
        UUID messageId,
        UUID channelId,
        UUID senderId,
        String senderUsername,
        String content,
        List<MessageMediaAttachment> mediaAttachments,
        Instant sentAt,
        Instant editedAt

) {

}
