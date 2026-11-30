package com.strife.system.auth.service.security.jwt;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import org.springframework.util.StringUtils;
import com.strife.system.security.constant.TokenFormat;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.strife.system.auth.service.application.domain.service.dto.response.UserResponse;
import com.strife.system.auth.service.application.domain.service.ports.outputs.security.AccessTokenIssuer;
import com.strife.system.auth.service.security.config.JwtPropertiesConfig;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JwtTokenIssuer implements AccessTokenIssuer {

    private final SecretKey secretKey;

    private JwtPropertiesConfig jwtPropertiesConfig;

    public JwtTokenIssuer(JwtPropertiesConfig jwtPropertiesConfig) {
        this.secretKey = Keys.hmacShaKeyFor(jwtPropertiesConfig.secret().getBytes(StandardCharsets.UTF_8));
        this.jwtPropertiesConfig = jwtPropertiesConfig;
    }

    @Override
    public String issueToken(UserResponse user) {
        log.info("Generating token for user {} ", user.username());

        Map<String, String> claims = Map.of(TokenFormat.USERNAME_CLAIM, user.username());

        Date now = new Date();

        return Jwts.builder()
                .subject(user.id().toString())
                .claims(claims)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + jwtPropertiesConfig.expiration()))
                .signWith(secretKey, Jwts.SIG.HS256)
                .compact();
    }
}
