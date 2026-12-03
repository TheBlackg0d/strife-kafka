package com.strife.system.kafka.config.data;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Producer settings. Binds the {@code kafka-producer-config} block of application.yml.
 *
 * @param keySerializerClass    fully qualified key serializer class name
 * @param valueSerializerClass  fully qualified value serializer class name
 * @param compressionType       none, gzip, snappy, lz4 or zstd
 * @param acks                  0, 1 or all
 * @param batchSize             base batch size in bytes
 * @param batchSizeBoostFactor  multiplier applied to {@code batchSize}
 * @param lingerMs              time to wait for more records before sending a batch
 * @param requestTimeoutMs      max time to wait for a broker response
 * @param retryCount            retries on transient send failures
 */
@ConfigurationProperties(prefix = "kafka-producer-config")
public record KafkaProducerConfigData(
        String keySerializerClass,
        String valueSerializerClass,
        String compressionType,
        String acks,
        Integer batchSize,
        Integer batchSizeBoostFactor,
        Integer lingerMs,
        Integer requestTimeoutMs,
        Integer retryCount) {
}
