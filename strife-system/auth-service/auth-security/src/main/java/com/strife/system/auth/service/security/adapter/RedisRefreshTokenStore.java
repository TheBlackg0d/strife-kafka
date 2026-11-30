package com.strife.system.auth.service.security.adapter;

import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;

import com.strife.system.auth.service.application.domain.service.dto.response.RefreshToken;
import com.strife.system.auth.service.application.domain.service.ports.outputs.security.RefreshTokenStore;
import com.strife.system.auth.service.security.entity.RedisRefreshToken;
import com.strife.system.auth.service.security.repository.RedisRefreshTokenRepository;

public class RedisRefreshTokenStore implements RefreshTokenStore {

    private final RedisRefreshTokenRepository redisRefreshTokenRepository;

    @Value("${jwt.refresh-token.expiration}")
    private Long refreshTokenExpirationInSeconds;

    public RedisRefreshTokenStore(RedisRefreshTokenRepository redisRefreshTokenRepository) {
        this.redisRefreshTokenRepository = redisRefreshTokenRepository;
    }

    @Override
    public RefreshToken create(UUID accountId) {
        UUID refreshToken = UUID.randomUUID();
        redisRefreshTokenRepository
                .save(new RedisRefreshToken(accountId, refreshToken, refreshTokenExpirationInSeconds));

        return new RefreshToken(refreshToken, accountId);
    }

    @Override
    public RefreshToken findValid(UUID token) {
        RedisRefreshToken redisRefreshToken = redisRefreshTokenRepository.findById(token)
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));

        return new RefreshToken(redisRefreshToken.getRefreshToken(), redisRefreshToken.getAccountId());
    }

    @Override
    public RefreshToken rotate(UUID refreshOldToken) {
        RedisRefreshToken redisRefreshToken = redisRefreshTokenRepository.findById(refreshOldToken)
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));

        UUID newToken = UUID.randomUUID();
        redisRefreshTokenRepository.save(
                new RedisRefreshToken(redisRefreshToken.getAccountId(), newToken, refreshTokenExpirationInSeconds));
        redisRefreshTokenRepository.deleteById(refreshOldToken);

        return new RefreshToken(newToken, redisRefreshToken.getAccountId());
    }

    @Override
    public void revoke(UUID refreshToken) {
        redisRefreshTokenRepository.deleteById(refreshToken);
    }

    @Override
    public void revokeAll(UUID accountId) {
        redisRefreshTokenRepository.deleteByAccountId(accountId);
    }

}
