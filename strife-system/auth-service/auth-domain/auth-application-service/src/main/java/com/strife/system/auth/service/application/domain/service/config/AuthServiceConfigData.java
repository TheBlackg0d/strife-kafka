package com.strife.system.auth.service.application.domain.service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "auth-service")
public record AuthServiceConfigData(
        String authAccountRegisteredTopic,
        Integer outboxMaxRetries,
        Long outboxRetryBaseDelayMs) {
}
