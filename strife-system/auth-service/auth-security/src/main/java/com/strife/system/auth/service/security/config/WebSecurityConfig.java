package com.strife.system.auth.service.security.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import com.strife.system.security.config.BaseWebSecurityConfig;
import com.strife.system.security.filter.JwtAuthenticationFilter;
import com.strife.system.security.filter.JwtAuthentificationEntryPoint;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends BaseWebSecurityConfig {

    public WebSecurityConfig(JwtAuthentificationEntryPoint jwtAuthentificationEntryPoint,
            JwtAuthenticationFilter jwtAuthenticationFilter) {
        super(jwtAuthentificationEntryPoint, jwtAuthenticationFilter);
    }

    @Override
    protected String[] publicPaths() {
        return new String[] { "/api/auth/**" };
    }

}
