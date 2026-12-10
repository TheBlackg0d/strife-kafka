package com.strife.system.auth.service.messaging.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.auth.service.application.domain.service.outbox.model.AccountCreatedEventPayload;
import com.strife.system.kafka.model.avro.AccountRegisteredAvroModel;

@Component
public class AccountMessagingDataMapper {

    public AccountRegisteredAvroModel accountCreatedEventPayloadToAvroModel(String outboxId,
            AccountCreatedEventPayload eventPayload) {
        return AccountRegisteredAvroModel.newBuilder()
                .setEventId(outboxId)
                .setAccountId(eventPayload.accountId().toString())
                .setUsername(eventPayload.username())
                .setCreatedAt(eventPayload.createdAt().toInstant())
                .build();
    }
}
