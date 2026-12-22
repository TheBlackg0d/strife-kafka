package com.strife.system.messaging.service.messaging.mapper;

import java.time.ZonedDateTime;
import java.util.List;

import org.springframework.stereotype.Component;

import com.strife.system.kafka.model.avro.MessageChangedAvroModel;
import com.strife.system.kafka.model.avro.MessageEventTypeAvro;
import com.strife.system.kafka.model.avro.MessageMediaAttachmentAvro;
import com.strife.system.messaging.service.application.service.dto.response.message.MessageMediaAttachment;
import com.strife.system.messaging.service.application.service.outbox.model.MessageEventPayload;

@Component
public class MessageEventDataMapper {

    public MessageChangedAvroModel toMessageChangedAvroModel(String outboxId, MessageEventTypeAvro eventType,
            ZonedDateTime occurredAt, MessageEventPayload payload) {
        return MessageChangedAvroModel.newBuilder()
                .setEventId(outboxId)
                .setEventType(eventType)
                .setMessageId(payload.messageId().toString())
                .setChannelId(payload.channelId().toString())
                .setSenderId(payload.senderId().toString())
                .setSenderUsername(payload.senderUsername())
                .setContent(payload.content())
                .setMediaAttachments(toMediaAttachmentsAvro(payload.mediaAttachments()))
                .setSentAt(payload.sentAt())
                .setEditedAt(payload.editedAt())
                .setOccurredAt(occurredAt.toInstant())
                .build();
    }

    private List<MessageMediaAttachmentAvro> toMediaAttachmentsAvro(List<MessageMediaAttachment> attachments) {
        if (attachments == null) {
            return List.of();
        }
        return attachments.stream()
                .map(attachment -> MessageMediaAttachmentAvro.newBuilder()
                        .setContentType(attachment.contentType())
                        .setFileName(attachment.fileName())
                        .build())
                .toList();
    }
}
