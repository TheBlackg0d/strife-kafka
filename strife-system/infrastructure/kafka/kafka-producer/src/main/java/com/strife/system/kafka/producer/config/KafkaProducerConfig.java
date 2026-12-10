package com.strife.system.kafka.producer.config;

import com.strife.system.kafka.config.data.KafkaConfigData;
import com.strife.system.kafka.config.data.KafkaProducerConfigData;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * Builds the producer factory and {@link KafkaTemplate} from the
 * {@code kafka-config} and {@code kafka-producer-config} blocks of application.yml.
 *
 * @param <K> record key type
 * @param <V> record value type
 */
@Configuration
public class KafkaProducerConfig<K extends Serializable, V> {

    private static final String SCHEMA_REGISTRY_URL_KEY = "schema.registry.url";

    private final KafkaConfigData kafkaConfigData;
    private final KafkaProducerConfigData kafkaProducerConfigData;

    public KafkaProducerConfig(KafkaConfigData kafkaConfigData,
                               KafkaProducerConfigData kafkaProducerConfigData) {
        this.kafkaConfigData = kafkaConfigData;
        this.kafkaProducerConfigData = kafkaProducerConfigData;
    }

    @Bean
    public Map<String, Object> producerConfig() {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaConfigData.bootstrapServers());
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, kafkaProducerConfigData.keySerializerClass());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, kafkaProducerConfigData.valueSerializerClass());
        props.put(ProducerConfig.BATCH_SIZE_CONFIG,
                kafkaProducerConfigData.batchSize() * kafkaProducerConfigData.batchSizeBoostFactor());
        props.put(ProducerConfig.LINGER_MS_CONFIG, kafkaProducerConfigData.lingerMs());
        props.put(ProducerConfig.COMPRESSION_TYPE_CONFIG, kafkaProducerConfigData.compressionType());
        props.put(ProducerConfig.ACKS_CONFIG, kafkaProducerConfigData.acks());
        props.put(ProducerConfig.REQUEST_TIMEOUT_MS_CONFIG, kafkaProducerConfigData.requestTimeoutMs());
        props.put(ProducerConfig.RETRIES_CONFIG, kafkaProducerConfigData.retryCount());
        if (kafkaConfigData.schemaRegistryUrl() != null) {
            props.put(SCHEMA_REGISTRY_URL_KEY, kafkaConfigData.schemaRegistryUrl());
        }
        return props;
    }

    @Bean
    public ProducerFactory<K, V> producerFactory() {
        return new DefaultKafkaProducerFactory<>(producerConfig());
    }

    @Bean
    public KafkaTemplate<K, V> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }
}
