package com.strife.system.user.service.security.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import com.strife.system.security.config.BaseWebSecurityConfig;
import com.strife.system.security.filter.JwtAuthenticationFilter;
import com.strife.system.security.filter.JwtAuthentificationEntryPoint;

@Configuration
@EnableWebSecurity
public class UserServiceWebSecurityConfig extends BaseWebSecurityConfig {

    public UserServiceWebSecurityConfig(JwtAuthentificationEntryPoint jwtAuthentificationEntryPoint,
            JwtAuthenticationFilter jwtAuthenticationFilter) {
        super(jwtAuthentificationEntryPoint, jwtAuthenticationFilter);
    }
}
