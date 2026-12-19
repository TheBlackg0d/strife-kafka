package com.strife.system.user.service.application.service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "user-service")
public record UserServiceConfigData(
        String userRelationshipChangedTopic,
        Integer outboxMaxRetries,
        Long outboxRetryBaseDelayMs) {

}
