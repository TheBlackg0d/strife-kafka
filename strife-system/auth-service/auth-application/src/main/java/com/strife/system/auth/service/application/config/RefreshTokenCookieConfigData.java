package com.strife.system.auth.service.application.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("refresh-token-cookie")
public record RefreshTokenCookieConfigData(
                boolean secure,
                boolean httpOnly,
                String sameSite,
                String name,
                int expiration) {

}
