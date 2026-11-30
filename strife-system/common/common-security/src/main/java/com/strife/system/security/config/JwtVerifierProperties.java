package com.strife.system.security.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Settings a service needs to verify access tokens issued by auth-service.
 * Binds {@code jwt.secret}; it must be the same secret auth-service signs with.
 */
@ConfigurationProperties(prefix = "jwt")
public record JwtVerifierProperties(String secret) {
}
