package com.strife.system.security.jwt;

import java.util.UUID;

import org.springframework.security.core.AuthenticatedPrincipal;

public record JwtPrincipal(UUID id, String username) implements AuthenticatedPrincipal {

    @Override
    public String getName() {
        return username;
    }
}
