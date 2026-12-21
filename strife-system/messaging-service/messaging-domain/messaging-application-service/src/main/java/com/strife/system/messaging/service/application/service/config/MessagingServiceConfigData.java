package com.strife.system.messaging.service.application.service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "messaging-service")
public record MessagingServiceConfigData(
        String messageChangedTopic,
        Integer outboxMaxRetries,
        Long outboxRetryBaseDelayMs) {

}
