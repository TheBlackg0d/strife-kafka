package com.strife.system.auth.service.application.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("refresh-token-cookie")
public record RefreshTokenCookieConfigData(
        boolean secure,
        boolean httpOnly,
        String sameSite,
        String name,
        int expiration) {

}
