package com.strife.system.kafka.config.data;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Consumer settings. Binds the {@code kafka-consumer-config} block of application.yml.
 * The consumer group id is not here: each listener sets its own.
 *
 * @param keyDeserializer                    fully qualified key deserializer class name
 * @param valueDeserializer                  fully qualified value deserializer class name
 * @param autoOffsetReset                    earliest, latest or none
 * @param batchListener                      true to receive records as a list
 * @param autoStartup                        start listener containers with the application
 * @param concurrencyLevel                   consumer threads per listener container
 * @param sessionTimeoutMs                   time before a silent consumer is removed from the group
 * @param heartbeatIntervalMs                heartbeat interval to the group coordinator
 * @param maxPollIntervalMs                  max time between polls before a rebalance
 * @param maxPollRecords                     max records returned by one poll
 * @param maxPartitionFetchBytesDefault      base max bytes fetched per partition
 * @param maxPartitionFetchBytesBoostFactor  multiplier applied to {@code maxPartitionFetchBytesDefault}
 * @param pollTimeoutMs                      how long a poll blocks waiting for records
 * @param retryIntervalMs                    wait between retries of a failed record (default 1000)
 * @param retryMaxAttempts                   retries after the first failure before the record goes to the
 *                                           dead-letter topic (default 3)
 * @param deadLetterTopicSuffix              appended to the original topic name to name its dead-letter
 *                                           topic (default ".DLT")
 */
@ConfigurationProperties(prefix = "kafka-consumer-config")
public record KafkaConsumerConfigData(
        String keyDeserializer,
        String valueDeserializer,
        String autoOffsetReset,
        Boolean batchListener,
        Boolean autoStartup,
        Integer concurrencyLevel,
        Integer sessionTimeoutMs,
        Integer heartbeatIntervalMs,
        Integer maxPollIntervalMs,
        Integer maxPollRecords,
        Integer maxPartitionFetchBytesDefault,
        Integer maxPartitionFetchBytesBoostFactor,
        Long pollTimeoutMs,
        Long retryIntervalMs,
        Long retryMaxAttempts,
        String deadLetterTopicSuffix) {

    public KafkaConsumerConfigData {
        if (retryIntervalMs == null) {
            retryIntervalMs = 1000L;
        }
        if (retryMaxAttempts == null) {
            retryMaxAttempts = 3L;
        }
        if (deadLetterTopicSuffix == null || deadLetterTopicSuffix.isBlank()) {
            deadLetterTopicSuffix = ".DLT";
        }
    }
}
