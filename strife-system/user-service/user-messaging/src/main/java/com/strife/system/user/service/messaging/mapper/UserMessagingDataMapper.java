package com.strife.system.user.service.messaging.mapper;

import org.springframework.stereotype.Component;
import java.util.UUID;

import com.strife.system.kafka.model.avro.AccountRegisteredAvroModel;
import com.strife.system.user.service.application.service.dto.event.AccountRegisteredMessage;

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
}
