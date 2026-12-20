package com.strife.system.messaging.service.messaging.listener;

import java.util.List;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.listener.BatchListenerFailedException;
import org.springframework.stereotype.Component;

import com.strife.system.kafka.consumer.KafkaConsumer;
import com.strife.system.kafka.model.avro.RelationshipChangedAvroModel;
import com.strife.system.messaging.service.application.service.port.input.message.RelationshipChangedMessageListener;
import com.strife.system.messaging.service.messaging.mapper.RelationshipEventDataMapper;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@AllArgsConstructor
public class RelationshipChangedKafkaListener implements KafkaConsumer<RelationshipChangedAvroModel> {

    private final RelationshipChangedMessageListener relationshipChangedMessageListener;

    private final RelationshipEventDataMapper mapper;

    @Override
    @KafkaListener(topics = "${messaging-service.user-relationship-changed-topic}", id = "${messaging-service.relationship-changed-consumer-group-id}")
    public void receive(List<RelationshipChangedAvroModel> messages, List<String> keys, List<Integer> partitions,
            List<Long> offsets) {

        for (int i = 0; i < messages.size(); i++) {
            try {
                relationshipChangedMessageListener.relationshipChanged(
                        mapper.toRelationshipChangedMessage(messages.get(i)));
            } catch (RuntimeException e) {
                throw new BatchListenerFailedException("Error processing message at index " + i, e, i);
            }

        }
    }

}
