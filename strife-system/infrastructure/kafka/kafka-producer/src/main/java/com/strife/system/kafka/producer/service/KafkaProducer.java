package com.strife.system.kafka.producer.service;

import org.apache.avro.specific.SpecificRecordBase;
import org.springframework.kafka.support.SendResult;

import java.io.Serializable;
import java.util.concurrent.CompletableFuture;

public interface KafkaProducer<K extends Serializable, V extends SpecificRecordBase> {

    /**
     * Sends the record asynchronously. The returned future completes when the broker
     * acknowledges the record, or completes exceptionally when delivery fails
     * (at the latest after the producer's delivery.timeout.ms).
     *
     * @throws com.strife.system.kafka.producer.exception.KafkaProducerException if the record
     *         cannot even be handed to the producer (serialization, schema registry, ...)
     */
    CompletableFuture<SendResult<K, V>> send(String topicName, K key, V message);

}
