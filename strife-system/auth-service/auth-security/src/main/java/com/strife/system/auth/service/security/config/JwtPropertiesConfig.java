package com.strife.system.auth.service.security.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "jwt")
public record JwtPropertiesConfig(
        String usernameClaim,
        String secret,
        @DefaultValue("300000") long expiration,
        @DefaultValue("Bearer") String bearerPrefix,
        @DefaultValue RefreshToken refreshToken) {

    public record RefreshToken(@DefaultValue("604800") long expiration) {
    }
}