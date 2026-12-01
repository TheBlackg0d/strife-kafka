package com.strife.system.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.strife.system.security.filter.JwtAuthenticationFilter;
import com.strife.system.security.filter.JwtAuthentificationEntryPoint;

public abstract class BaseWebSecurityConfig {

    private static final String[] ACTUATOR_PUBLIC_PATHS = { "/actuator/health/**", "/actuator/info" };

    private final JwtAuthentificationEntryPoint jwtAuthentificationEntryPoint;

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    protected BaseWebSecurityConfig(JwtAuthentificationEntryPoint jwtAuthentificationEntryPoint,
            JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthentificationEntryPoint = jwtAuthentificationEntryPoint;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    protected String[] publicPaths() {
        return new String[0];
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        String[] publicPaths = publicPaths();
        http.csrf(csrf -> csrf.disable())
                .exceptionHandling(exception -> exception.authenticationEntryPoint(jwtAuthentificationEntryPoint))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> {
                    if (publicPaths.length > 0) {
                        auth.requestMatchers(publicPaths).permitAll();
                    }
                    auth.requestMatchers(ACTUATOR_PUBLIC_PATHS).permitAll()
                            .anyRequest().authenticated();
                });
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

}
