package com.strife.system.auth.service.security.adapter;

import java.util.Date;
import java.util.Map;

import com.strife.system.auth.service.application.domain.service.ports.outputs.security.AccessTokenIssuer;
import com.strife.system.auth.service.domain.core.entity.Account;

import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Slf4j
public class JwtTokenIssuer implements AccessTokenIssuer {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String issueToken(Account account) {
        log.info("Generating token for user {} ", account.getUsername().getName());

        Map<String, Object> claims = objectMapper.convertValue(account, new TypeReference<Map<String, Object>>() {
        });

        Date now = new Date();

        return Jwts.builder()
                .subject(account.getUsername().getName())
                .claims(claims)
                .issuedAt(now)
                .compact();
    }

}
