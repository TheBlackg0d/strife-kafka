package com.strife.system.messaging.service.messaging.publisher;

import java.util.concurrent.CompletableFuture;

import com.strife.system.kafka.model.avro.MessageChangedAvroModel;
import com.strife.system.kafka.model.avro.MessageEventTypeAvro;
import com.strife.system.kafka.producer.KafkaMessageHelper;
import com.strife.system.kafka.producer.service.KafkaProducer;
import com.strife.system.messaging.service.application.service.config.MessagingServiceConfigData;
import com.strife.system.messaging.service.application.service.outbox.model.MessageEventPayload;
import com.strife.system.messaging.service.messaging.mapper.MessageEventDataMapper;
import com.strife.system.outbox.model.OutboxMessage;
import com.strife.system.outbox.port.OutboxPublisher;

import lombok.extern.slf4j.Slf4j;

/**
 * Sends a message outbox event to the message-changed topic. Posted, edited and deleted events
 * share one topic and are keyed by channelId, so every event of a channel lands on the same
 * partition and consumers read them in the order the outbox scheduler sent them.
 */
@Slf4j
abstract class AbstractMessageEventKafkaPublisher implements OutboxPublisher {

    private final KafkaProducer<String, MessageChangedAvroModel> kafkaProducer;
    private final MessageEventDataMapper messageEventDataMapper;
    private final MessagingServiceConfigData messagingServiceConfigData;
    private final KafkaMessageHelper kafkaMessageHelper;
    private final MessageEventTypeAvro eventType;

    protected AbstractMessageEventKafkaPublisher(KafkaProducer<String, MessageChangedAvroModel> kafkaProducer,
            MessageEventDataMapper messageEventDataMapper, MessagingServiceConfigData messagingServiceConfigData,
            KafkaMessageHelper kafkaMessageHelper, MessageEventTypeAvro eventType) {
        this.kafkaProducer = kafkaProducer;
        this.messageEventDataMapper = messageEventDataMapper;
        this.messagingServiceConfigData = messagingServiceConfigData;
        this.kafkaMessageHelper = kafkaMessageHelper;
        this.eventType = eventType;
    }

    @Override
    public CompletableFuture<Void> publish(OutboxMessage message) {
        MessageEventPayload payload = kafkaMessageHelper.getEventPayload(message.payload(),
                MessageEventPayload.class);
        log.info("Publishing message {} event for message {} in channel {} from outbox message {}", eventType,
                payload.messageId(), payload.channelId(), message.id());

        MessageChangedAvroModel avroModel = messageEventDataMapper.toMessageChangedAvroModel(
                message.id().toString(), eventType, message.createdAt(), payload);

        String topic = messagingServiceConfigData.messageChangedTopic();

        return kafkaProducer.send(topic, payload.channelId().toString(), avroModel)
                .thenAccept(result -> log.info(
                        "MessageChangedAvroModel ({}) for outbox message {} sent to topic {} partition {} offset {}",
                        eventType, message.id(), topic, result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset()));
    }
}
