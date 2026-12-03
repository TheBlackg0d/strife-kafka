package com.strife.system.kafka.config.data;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Cluster-level Kafka settings shared by producers, consumers and topic creation.
 * Binds the {@code kafka-config} block of application.yml.
 *
 * @param bootstrapServers  comma-separated broker list, e.g. {@code localhost:29092,localhost:39092}
 * @param numOfPartitions   partitions for topics created by the application
 * @param replicationFactor replicas per partition (must be &lt;= number of brokers)
 */
@ConfigurationProperties(prefix = "kafka-config")
public record KafkaConfigData(
        String bootstrapServers,
        Integer numOfPartitions,
        Short replicationFactor) {
}
