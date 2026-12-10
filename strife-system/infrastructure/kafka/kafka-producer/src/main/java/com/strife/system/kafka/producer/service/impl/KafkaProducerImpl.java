package com.strife.system.kafka.producer.service.impl;

import com.strife.system.kafka.producer.exception.KafkaProducerException;
import com.strife.system.kafka.producer.service.KafkaProducer;

import lombok.extern.slf4j.Slf4j;

import org.apache.avro.specific.SpecificRecordBase;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
public class KafkaProducerImpl<K extends Serializable, V extends SpecificRecordBase> implements KafkaProducer<K, V> {

    private final KafkaTemplate<K, V> kafkaTemplate;

    public KafkaProducerImpl(KafkaTemplate<K, V> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public CompletableFuture<SendResult<K, V>> send(String topicName, K key, V message) {
        log.info("Sending message={} to topic={}", message, topicName);
        try {
            return kafkaTemplate.send(topicName, key, message);
        } catch (RuntimeException e) {
            // Synchronous failure (serialization, schema registry, metadata timeout...).
            log.error("Failed to send message={} to topic={}", message, topicName, e);
            throw new KafkaProducerException("Failed to send message to topic " + topicName, e);
        }
    }
}
