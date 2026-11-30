package com.strife.system.auth.service.application.domain.service.handler;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.auth.service.domain.core.exception.DomainRessourceNotFoundException;
import com.strife.system.auth.service.domain.core.valueobject.Password;

import lombok.extern.slf4j.Slf4j;

import com.strife.system.auth.service.domain.core.entity.Account;
import com.strife.system.auth.service.application.domain.service.dto.commands.LoggedUserCommand;

import com.strife.system.auth.service.application.domain.service.dto.commands.RegisterCommand;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthResponse;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthTokens;
import com.strife.system.auth.service.application.domain.service.dto.response.RefreshToken;
import com.strife.system.auth.service.application.domain.service.mapper.AccountDataMapper;
import com.strife.system.auth.service.application.domain.service.ports.outputs.repository.AccountRepository;
import com.strife.system.auth.service.application.domain.service.ports.outputs.security.AccessTokenIssuer;
import com.strife.system.auth.service.application.domain.service.ports.outputs.security.PasswordHasher;
import com.strife.system.auth.service.application.domain.service.ports.outputs.security.RefreshTokenStore;

@Component
@Slf4j
public class AccountCommandHandler {

    private final AccountDataMapper accountDataMapper;

    private final AccountRepository accountRepository;

    private final RefreshTokenStore refreshTokenStore;

    private final AccessTokenIssuer accessTokenIssuer;

    private final PasswordHasher passwordHasher;

    public AccountCommandHandler(AccountDataMapper accountDataMapper, AccountRepository accountRepository,
            RefreshTokenStore refreshTokenStore, AccessTokenIssuer accessTokenIssuer, PasswordHasher passwordHasher) {
        this.accountDataMapper = accountDataMapper;
        this.accountRepository = accountRepository;
        this.refreshTokenStore = refreshTokenStore;
        this.accessTokenIssuer = accessTokenIssuer;
        this.passwordHasher = passwordHasher;
    }

    public AuthResponse register(RegisterCommand registerCommand) {
        log.info("Registering account with username: {}", registerCommand.username());
        Account account = accountDataMapper.registerCommandToAccount(registerCommand);

        account.validateRegister();

        account.initAccount();

        String hashedPassword = passwordHasher.hashPassword(registerCommand.password());

        account.setHashPassword(hashedPassword);

        account = accountRepository.save(account);

        RefreshToken refreshToken = refreshTokenStore.create(account.getId().getValue());

        String jwtToken = this.accessTokenIssuer.issueToken(accountDataMapper.accountToUserResponse(account));

        log.info("Account registered with ID: {}", account.getId().getValue());

        return accountDataMapper.accountToAuthResponse(account, refreshToken.refreshToken(), jwtToken);
    }

    public AuthResponse login(LoggedUserCommand loggedUserCommand) {
        log.info("Logging in account with username: {}", loggedUserCommand.username());
        Account account = accountRepository.findByUsername(loggedUserCommand.username())
                .orElseThrow(() -> new DomainRessourceNotFoundException("Invalid credentials"));

        boolean passwordMatches = passwordHasher.matches(loggedUserCommand.password(),
                account.getPassword().getPasswordHash());

        if (!passwordMatches) {
            throw new DomainRessourceNotFoundException("Invalid credentials");
        }

        RefreshToken refreshToken = refreshTokenStore.create(account.getId().getValue());

        String jwtToken = this.accessTokenIssuer.issueToken(accountDataMapper.accountToUserResponse(account));

        log.info("Account logged in with ID: {}", account.getId().getValue());
        return accountDataMapper.accountToAuthResponse(account, refreshToken.refreshToken(), jwtToken);
    }

    public AuthTokens refresh(UUID refreshToken) {
        log.info("Refreshing tokens for refresh token: {}", refreshToken);

        RefreshToken existingRefreshToken = refreshTokenStore.findValid(refreshToken);

        Account account = accountRepository.findById(existingRefreshToken.accountId())
                .orElseThrow(() -> new DomainRessourceNotFoundException("Account not found"));

        RefreshToken newRefreshToken = refreshTokenStore.rotate(existingRefreshToken.refreshToken());

        String jwtToken = this.accessTokenIssuer.issueToken(accountDataMapper.accountToUserResponse(account));

        log.info("Tokens refreshed for account with ID: {}", account.getId().getValue());

        return new AuthTokens(newRefreshToken.refreshToken(), jwtToken);
    }

    public void logout(UUID refreshToken) {
        log.info("Logging out account");
        refreshTokenStore.revoke(refreshToken);
    }

}
