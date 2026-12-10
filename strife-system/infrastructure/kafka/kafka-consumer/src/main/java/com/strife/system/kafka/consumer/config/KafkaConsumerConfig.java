package com.strife.system.kafka.consumer.config;

import com.strife.system.kafka.config.data.KafkaConfigData;
import com.strife.system.kafka.config.data.KafkaConsumerConfigData;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.KafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * Builds the consumer factory and the default listener container factory from
 * the
 * {@code kafka-config} and {@code kafka-consumer-config} blocks of
 * application.yml.
 * The group id is not set here: each {@code @KafkaListener} sets its own
 * {@code groupId}.
 *
 * @param <K> record key type
 * @param <V> record value type
 */
@Configuration
public class KafkaConsumerConfig<K extends Serializable, V> {

    private static final String SCHEMA_REGISTRY_URL_KEY = "schema.registry.url";
    private static final String SPECIFIC_AVRO_READER_KEY = "specific.avro.reader";

    private final KafkaConfigData kafkaConfigData;
    private final KafkaConsumerConfigData kafkaConsumerConfigData;

    public KafkaConsumerConfig(KafkaConfigData kafkaConfigData,
            KafkaConsumerConfigData kafkaConsumerConfigData) {
        this.kafkaConfigData = kafkaConfigData;
        this.kafkaConsumerConfigData = kafkaConsumerConfigData;
    }

    @Bean
    public Map<String, Object> consumerConfigs() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaConfigData.bootstrapServers());
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, kafkaConsumerConfigData.keyDeserializer());
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, kafkaConsumerConfigData.valueDeserializer());
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, kafkaConsumerConfigData.autoOffsetReset());
        props.put(ConsumerConfig.SESSION_TIMEOUT_MS_CONFIG, kafkaConsumerConfigData.sessionTimeoutMs());
        props.put(ConsumerConfig.HEARTBEAT_INTERVAL_MS_CONFIG, kafkaConsumerConfigData.heartbeatIntervalMs());
        props.put(ConsumerConfig.MAX_POLL_INTERVAL_MS_CONFIG, kafkaConsumerConfigData.maxPollIntervalMs());
        props.put(ConsumerConfig.MAX_POLL_RECORDS_CONFIG, kafkaConsumerConfigData.maxPollRecords());
        props.put(ConsumerConfig.MAX_PARTITION_FETCH_BYTES_CONFIG,
                kafkaConsumerConfigData.maxPartitionFetchBytesDefault()
                        * kafkaConsumerConfigData.maxPartitionFetchBytesBoostFactor());
        if (kafkaConfigData.schemaRegistryUrl() != null) {
            props.put(SCHEMA_REGISTRY_URL_KEY, kafkaConfigData.schemaRegistryUrl());
            // deserialize into the generated SpecificRecord classes instead of GenericRecord
            props.put(SPECIFIC_AVRO_READER_KEY, true);
        }
        return props;
    }

    @Bean
    public ConsumerFactory<K, V> consumerFactory() {
        return new DefaultKafkaConsumerFactory<>(consumerConfigs());
    }

    /**
     * Named {@code kafkaListenerContainerFactory} so every {@code @KafkaListener}
     * uses it without naming a container factory.
     */
    @Bean
    public KafkaListenerContainerFactory<ConcurrentMessageListenerContainer<K, V>> kafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<K, V> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory());
        factory.setBatchListener(kafkaConsumerConfigData.batchListener());
        factory.setConcurrency(kafkaConsumerConfigData.concurrencyLevel());
        factory.setAutoStartup(kafkaConsumerConfigData.autoStartup());
        factory.getContainerProperties().setPollTimeout(kafkaConsumerConfigData.pollTimeoutMs());
        return factory;
    }
}
