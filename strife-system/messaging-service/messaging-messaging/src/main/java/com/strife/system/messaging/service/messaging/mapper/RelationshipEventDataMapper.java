package com.strife.system.messaging.service.messaging.mapper;

import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.kafka.model.avro.RelationshipChangedAvroModel;
import com.strife.system.kafka.model.avro.RelationshipStatusAvro;
import com.strife.system.messaging.service.application.service.dto.event.RelationshipChangedMessage;
import com.strife.system.messaging.service.domain.core.valueobject.RelationshipStatus;

@Component
public class RelationshipEventDataMapper {

    public RelationshipChangedMessage toRelationshipChangedMessage(RelationshipChangedAvroModel avroModel) {

        return RelationshipChangedMessage.builder()
                .relationshipId(UUID.fromString(avroModel.getRelationshipId()))
                .receiverId(UUID.fromString(avroModel.getReceiverId()))
                .eventId(avroModel.getEventId())
                .relationshipStatus(mapRelationshipStatus(avroModel.getStatus()))
                .requesterId(UUID.fromString(avroModel.getRequesterId()))
                .build();
    }

    private RelationshipStatus mapRelationshipStatus(RelationshipStatusAvro avroStatus) {

        Set<RelationshipStatusAvro> noneStatus = Set.of(
                RelationshipStatusAvro.PENDING,
                RelationshipStatusAvro.DENIED,
                RelationshipStatusAvro.REMOVED);

        if (noneStatus.contains(avroStatus)) {
            return RelationshipStatus.NONE;
        }

        if (avroStatus == RelationshipStatusAvro.ACCEPTED) {
            return RelationshipStatus.FRIEND;
        }

        if (avroStatus == RelationshipStatusAvro.BLOCKED) {
            return RelationshipStatus.BLOCKED;
        }

        return RelationshipStatus.NONE;
    }
}
