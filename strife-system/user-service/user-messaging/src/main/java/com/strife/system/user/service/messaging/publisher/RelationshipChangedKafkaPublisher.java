package com.strife.system.user.service.messaging.publisher;

import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Component;

import com.strife.system.kafka.model.avro.RelationshipChangedAvroModel;
import com.strife.system.kafka.producer.KafkaMessageHelper;
import com.strife.system.kafka.producer.service.KafkaProducer;
import com.strife.system.user.service.application.service.config.UserServiceConfigData;
import com.strife.system.user.service.application.service.outbox.model.RelationshipChangedEventPayload;
import com.strife.system.user.service.application.service.outbox.model.UserOutboxMessage;
import com.strife.system.user.service.application.service.ports.outputs.publisher.RelationshipChangedMessagePublisher;
import com.strife.system.user.service.messaging.mapper.UserMessagingDataMapper;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@AllArgsConstructor
public class RelationshipChangedKafkaPublisher implements RelationshipChangedMessagePublisher {

    private final KafkaProducer<String, RelationshipChangedAvroModel> kafkaProducer;

    private final UserMessagingDataMapper userMessagingDataMapper;

    private final UserServiceConfigData userServiceConfigData;

    private final KafkaMessageHelper kafkaMessagingHelper;

    @Override
    public CompletableFuture<Void> publish(UserOutboxMessage message) {
        RelationshipChangedEventPayload payload = kafkaMessagingHelper.getEventPayload(message.payload(),
                RelationshipChangedEventPayload.class);
        log.info("Publishing relationship changed event for payload: {} from outbox message {}", payload, message.id());

        RelationshipChangedAvroModel avroModel = userMessagingDataMapper
                .toRelationshipChangedAvroModel(message.id().toString(), payload);

        String topic = userServiceConfigData.userRelationshipChangedTopic();

        return kafkaProducer.send(topic, payload.relationshipId().toString(), avroModel).thenAccept(
                result -> log.info(
                        "RelationshipChangedAvroModel for outbox message {} sent to topic {} partition {} offset {}",
                        message.id(), topic, result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset()));

    }

}
