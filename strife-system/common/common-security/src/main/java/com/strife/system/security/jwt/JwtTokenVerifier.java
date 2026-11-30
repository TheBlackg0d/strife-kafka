package com.strife.system.security.jwt;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.strife.system.security.config.JwtVerifierProperties;
import com.strife.system.security.constant.TokenFormat;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenVerifier {

    private final SecretKey secretKey;

    public JwtTokenVerifier(JwtVerifierProperties jwtVerifierProperties) {
        this.secretKey = Keys.hmacShaKeyFor(jwtVerifierProperties.secret().getBytes(StandardCharsets.UTF_8));
    }

    public JwtPrincipal verify(String token) {

        Claims claims = Jwts.parser().verifyWith(secretKey).build()
                .parseSignedClaims(token)
                .getPayload();

        String userId = claims.getSubject();
        String username = (String) claims.get(TokenFormat.USERNAME_CLAIM);

        return new JwtPrincipal(UUID.fromString(userId), username);
    }
}
