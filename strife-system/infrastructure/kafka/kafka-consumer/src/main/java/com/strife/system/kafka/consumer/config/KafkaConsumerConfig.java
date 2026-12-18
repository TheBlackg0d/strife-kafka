package com.strife.system.kafka.consumer.config;

import com.strife.system.kafka.config.data.KafkaConfigData;
import com.strife.system.kafka.config.data.KafkaConsumerConfigData;

import io.confluent.kafka.serializers.KafkaAvroSerializer;

import org.apache.avro.specific.SpecificRecord;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.serialization.ByteArraySerializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.KafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaOperations;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.util.ClassUtils;
import org.springframework.util.backoff.FixedBackOff;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Builds the consumer factory and the default listener container factory from
 * the
 * {@code kafka-config} and {@code kafka-consumer-config} blocks of
 * application.yml.
 * The group id is not set here: each {@code @KafkaListener} sets its own
 * {@code groupId}.
 * <p>
 * Failed records are retried {@code retry-max-attempts} times, then published to
 * {@code <topic><dead-letter-topic-suffix>} (default {@code <topic>.DLT}) so one bad
 * record cannot block its partition. Records that cannot be deserialized go there
 * straight away, as raw bytes. Batch listeners should throw
 * {@link org.springframework.kafka.listener.BatchListenerFailedException} with the
 * index of the failing record, so only that record is dead-lettered.
 *
 * @param <K> record key type
 * @param <V> record value type
 */
@Configuration
public class KafkaConsumerConfig<K extends Serializable, V> implements DisposableBean {

    private static final String SCHEMA_REGISTRY_URL_KEY = "schema.registry.url";
    private static final String SPECIFIC_AVRO_READER_KEY = "specific.avro.reader";
    private static final String JACKSON_OBJECT_MAPPER = "tools.jackson.databind.ObjectMapper";
    private static final String JACKSON_JSON_SERIALIZER =
            "org.springframework.kafka.support.serializer.JacksonJsonSerializer";

    private final KafkaConfigData kafkaConfigData;
    private final KafkaConsumerConfigData kafkaConsumerConfigData;

    /** Producer factories created for dead-letter publishing, closed on shutdown. */
    private final List<DefaultKafkaProducerFactory<?, ?>> deadLetterProducerFactories = new ArrayList<>();

    public KafkaConsumerConfig(KafkaConfigData kafkaConfigData,
            KafkaConsumerConfigData kafkaConsumerConfigData) {
        this.kafkaConfigData = kafkaConfigData;
        this.kafkaConsumerConfigData = kafkaConsumerConfigData;
    }

    @Bean
    public Map<String, Object> consumerConfigs() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaConfigData.bootstrapServers());
        // ErrorHandlingDeserializer wraps the configured deserializers: a record that cannot be
        // deserialized reaches the error handler (and the dead-letter topic) instead of failing every poll
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        props.put(ErrorHandlingDeserializer.KEY_DESERIALIZER_CLASS, kafkaConsumerConfigData.keyDeserializer());
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        props.put(ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS, kafkaConsumerConfigData.valueDeserializer());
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
        factory.setCommonErrorHandler(deadLetterErrorHandler());
        return factory;
    }

    private DefaultErrorHandler deadLetterErrorHandler() {
        String suffix = kafkaConsumerConfigData.deadLetterTopicSuffix();
        DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(
                deadLetterTemplates(),
                // a negative partition lets Kafka pick one, so the DLT may have fewer partitions than the topic
                (consumerRecord, exception) -> new TopicPartition(consumerRecord.topic() + suffix, -1));
        return new DefaultErrorHandler(recoverer, new FixedBackOff(
                kafkaConsumerConfigData.retryIntervalMs(), kafkaConsumerConfigData.retryMaxAttempts()));
    }

    /**
     * One template per kind of value, matched in order: raw bytes (records that failed
     * deserialization), Avro records, then anything else as JSON.
     */
    private Map<Class<?>, KafkaOperations<?, ?>> deadLetterTemplates() {
        Map<Class<?>, KafkaOperations<?, ?>> templates = new LinkedHashMap<>();
        templates.put(byte[].class, deadLetterTemplate(ByteArraySerializer.class.getName()));
        if (kafkaConfigData.schemaRegistryUrl() != null) {
            templates.put(SpecificRecord.class, deadLetterTemplate(KafkaAvroSerializer.class.getName()));
        }
        // Jackson 3 is optional for spring-kafka: only services that use JSON values have it
        if (ClassUtils.isPresent(JACKSON_OBJECT_MAPPER, getClass().getClassLoader())) {
            templates.put(Object.class, deadLetterTemplate(JACKSON_JSON_SERIALIZER));
        }
        return templates;
    }

    private KafkaTemplate<Object, Object> deadLetterTemplate(String valueSerializer) {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaConfigData.bootstrapServers());
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, valueSerializer);
        props.put(ProducerConfig.ACKS_CONFIG, "all");
        if (kafkaConfigData.schemaRegistryUrl() != null) {
            props.put(SCHEMA_REGISTRY_URL_KEY, kafkaConfigData.schemaRegistryUrl());
        }
        DefaultKafkaProducerFactory<Object, Object> producerFactory = new DefaultKafkaProducerFactory<>(props);
        deadLetterProducerFactories.add(producerFactory);
        return new KafkaTemplate<>(producerFactory);
    }

    @Override
    public void destroy() {
        deadLetterProducerFactories.forEach(DefaultKafkaProducerFactory::destroy);
    }
}
