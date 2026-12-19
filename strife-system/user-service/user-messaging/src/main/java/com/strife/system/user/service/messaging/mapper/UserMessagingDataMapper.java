package com.strife.system.user.service.messaging.mapper;

import org.springframework.stereotype.Component;
import java.util.UUID;

import com.strife.system.kafka.model.avro.AccountRegisteredAvroModel;
import com.strife.system.kafka.model.avro.RelationshipChangedAvroModel;
import com.strife.system.kafka.model.avro.RelationshipStatusAvro;
import com.strife.system.user.service.application.service.dto.event.AccountRegisteredMessage;
import com.strife.system.user.service.application.service.outbox.model.RelationshipChangedEventPayload;
import com.strife.system.user.service.domain.core.valueobject.RelationshipStatus;

@Component
public class UserMessagingDataMapper {

    public AccountRegisteredMessage toAccountRegisteredMessage(AccountRegisteredAvroModel avroModel) {
        return AccountRegisteredMessage.builder()
                .eventId(avroModel.getEventId())
                .accountId(UUID.fromString(avroModel.getAccountId()))
                .username(avroModel.getUsername())
                .createdAt(avroModel.getCreatedAt())
                .build();
    }

    public RelationshipChangedAvroModel toRelationshipChangedAvroModel(String outboxId,
            RelationshipChangedEventPayload message) {
        return RelationshipChangedAvroModel.newBuilder()
                .setEventId(outboxId)
                .setReceiverId(message.receiverId().toString())
                .setRequesterId(message.requesterId().toString())
                .setRelationshipId(message.relationshipId().toString())
                .setStatus(toRelationshipStatusAvro(message.status()))
                .setOccurredAt(message.occurredAt().toInstant())
                .setStatusInitiatorId(message.statusInitiatorId().toString())
                .build();
    }

    private RelationshipStatusAvro toRelationshipStatusAvro(RelationshipStatus status) {
        return RelationshipStatusAvro.valueOf(status.name());
    }
}
