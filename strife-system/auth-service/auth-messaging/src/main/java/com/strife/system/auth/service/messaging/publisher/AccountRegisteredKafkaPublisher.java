package com.strife.system.auth.service.messaging.publisher;

import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Component;

import com.strife.system.auth.service.application.domain.service.config.AuthServiceConfigData;
import com.strife.system.auth.service.application.domain.service.outbox.model.AccountCreatedEventPayload;
import com.strife.system.auth.service.application.domain.service.outbox.model.AccountOutboxMessage;
import com.strife.system.auth.service.application.domain.service.ports.outputs.message.publisher.AccountCreatedMessagePublisher;
import com.strife.system.auth.service.messaging.mapper.AccountMessagingDataMapper;
import com.strife.system.kafka.model.avro.AccountRegisteredAvroModel;
import com.strife.system.kafka.producer.KafkaMessageHelper;
import com.strife.system.kafka.producer.service.KafkaProducer;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class AccountRegisteredKafkaPublisher implements AccountCreatedMessagePublisher {

    private final AccountMessagingDataMapper accountMessagingDataMapper;
    private final KafkaProducer<String, AccountRegisteredAvroModel> kafkaProducer;
    private final AuthServiceConfigData accountServiceConfigData;
    private final KafkaMessageHelper kafkaMessageHelper;

    public AccountRegisteredKafkaPublisher(AccountMessagingDataMapper accountMessagingDataMapper,
            KafkaProducer<String, AccountRegisteredAvroModel> kafkaProducer,
            AuthServiceConfigData accountServiceConfigData,
            KafkaMessageHelper kafkaMessageHelper) {
        this.accountMessagingDataMapper = accountMessagingDataMapper;
        this.kafkaProducer = kafkaProducer;
        this.accountServiceConfigData = accountServiceConfigData;
        this.kafkaMessageHelper = kafkaMessageHelper;
    }

    @Override
    public CompletableFuture<Void> publish(AccountOutboxMessage message) {
        AccountCreatedEventPayload payload = kafkaMessageHelper.getEventPayload(message.payload(),
                AccountCreatedEventPayload.class);
        log.info("Publishing account created event for account {} from outbox message {}", payload.accountId(),
                message.id());

        AccountRegisteredAvroModel avroModel = accountMessagingDataMapper
                .accountCreatedEventPayloadToAvroModel(message.id().toString(), payload);

        String topic = accountServiceConfigData.authAccountRegisteredTopic();

        return kafkaProducer.send(topic, payload.accountId().toString(), avroModel)
                .thenAccept(result -> log.info(
                        "AccountRegisteredAvroModel for outbox message {} sent to topic {} partition {} offset {}",
                        message.id(), topic, result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset()));
    }

}
