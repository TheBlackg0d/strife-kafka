package com.strife.system.messaging.service.security.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import com.strife.system.security.config.BaseWebSecurityConfig;
import com.strife.system.security.filter.JwtAuthenticationFilter;
import com.strife.system.security.filter.JwtAuthentificationEntryPoint;

/**
 * Every messaging endpoint needs a valid access token from auth-service, except the public
 * actuator paths in {@link BaseWebSecurityConfig}. The JWT filter puts a JwtPrincipal in the
 * security context, which controllers read with {@code @AuthenticationPrincipal}.
 */
@Configuration
@EnableWebSecurity
public class MessagingServiceWebSecurityConfig extends BaseWebSecurityConfig {

    public MessagingServiceWebSecurityConfig(JwtAuthentificationEntryPoint jwtAuthentificationEntryPoint,
            JwtAuthenticationFilter jwtAuthenticationFilter) {
        super(jwtAuthentificationEntryPoint, jwtAuthenticationFilter);
    }
}
