package com.strife.system.auth.service.application.domain.service.handler;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;

import com.strife.system.auth.service.domain.core.entity.Account;
import com.strife.system.auth.service.application.domain.service.AccountHelper;
import com.strife.system.auth.service.application.domain.service.dto.commands.LoggedUserCommand;

import com.strife.system.auth.service.application.domain.service.dto.commands.RegisterCommand;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthResponse;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthTokens;
import com.strife.system.auth.service.application.domain.service.dto.response.RefreshToken;
import com.strife.system.auth.service.application.domain.service.mapper.AccountDataMapper;
import com.strife.system.auth.service.application.domain.service.ports.outputs.security.AccessTokenIssuer;
import com.strife.system.auth.service.application.domain.service.ports.outputs.security.RefreshTokenStore;

@Component
@Slf4j
public class AccountCommandHandler {

    private final AccountDataMapper accountDataMapper;

    private final AccountHelper accountHelper;

    private final RefreshTokenStore refreshTokenStore;

    private final AccessTokenIssuer accessTokenIssuer;

    public AccountCommandHandler(AccountDataMapper accountDataMapper,
            RefreshTokenStore refreshTokenStore, AccessTokenIssuer accessTokenIssuer,
            AccountHelper accountHelper) {
        this.accountDataMapper = accountDataMapper;
        this.refreshTokenStore = refreshTokenStore;
        this.accessTokenIssuer = accessTokenIssuer;
        this.accountHelper = accountHelper;
    }

    @Transactional
    public AuthResponse register(RegisterCommand registerCommand) {
        log.info("Registering account with username: {}", registerCommand.username());
        Account account = accountHelper.persistAccount(registerCommand);

        RefreshToken refreshToken = refreshTokenStore.create(account.getId().getValue());

        String jwtToken = this.accessTokenIssuer.issueToken(accountDataMapper.accountToUserResponse(account));

        log.info("Account registered with ID: {}", account.getId().getValue());

        return accountDataMapper.accountToAuthResponse(account, refreshToken.refreshToken(), jwtToken);
    }

    @Transactional
    public AuthResponse login(LoggedUserCommand loggedUserCommand) {
        log.info("Logging in account with username: {}", loggedUserCommand.username());
        Account account = accountHelper.loginAccount(loggedUserCommand);

        RefreshToken refreshToken = refreshTokenStore.create(account.getId().getValue());

        String jwtToken = this.accessTokenIssuer.issueToken(accountDataMapper.accountToUserResponse(account));

        log.info("Account logged in with ID: {}", account.getId().getValue());
        return accountDataMapper.accountToAuthResponse(account, refreshToken.refreshToken(), jwtToken);
    }

    @Transactional
    public AuthTokens refresh(UUID refreshToken) {
        log.info("Refreshing tokens for refresh token: {}", refreshToken);

        RefreshToken existingRefreshToken = refreshTokenStore.findValid(refreshToken);

        Account account = accountHelper.findAccountById(existingRefreshToken.accountId());

        RefreshToken newRefreshToken = refreshTokenStore.rotate(existingRefreshToken.refreshToken());

        String jwtToken = this.accessTokenIssuer.issueToken(accountDataMapper.accountToUserResponse(account));

        log.info("Tokens refreshed for account with ID: {}", account.getId().getValue());

        return new AuthTokens(newRefreshToken.refreshToken(), jwtToken);
    }

    @Transactional
    public void logout(UUID refreshToken) {
        log.info("Logging out account");
        refreshTokenStore.revoke(refreshToken);
    }

}
