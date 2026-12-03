package com.strife.system.kafka.producer.service.impl;

import com.strife.system.kafka.producer.exception.KafkaProducerException;
import com.strife.system.kafka.producer.service.kafkaProducer;

import lombok.extern.slf4j.Slf4j;

import org.apache.avro.specific.SpecificRecordBase;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import org.springframework.kafka.KafkaException;

import java.io.Serializable;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
public class KafkaProducerImpl<K extends Serializable, V extends SpecificRecordBase> implements kafkaProducer<K, V> {

    private final KafkaTemplate<K, V> kafkaTemplate;

    public KafkaProducerImpl(KafkaTemplate<K, V> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void send(String topicName, K key, V message, CompletableFuture<SendResult<K, V>> future) {
        log.info("Sending message={} to topic={}", message, topicName);

        try {
            kafkaTemplate.send(topicName, key, message).whenComplete((result, ex) -> {
                if (ex != null) {
                    future.completeExceptionally(ex);
                } else {
                    future.complete(result);
                }
            });

        } catch (KafkaException e) {
            log.error("Failed to send message={} to topic={}", message, topicName, e);
            future.completeExceptionally(e);
            throw new KafkaProducerException("Failed to send message to topic " + topicName, e);
        }
    }
}
