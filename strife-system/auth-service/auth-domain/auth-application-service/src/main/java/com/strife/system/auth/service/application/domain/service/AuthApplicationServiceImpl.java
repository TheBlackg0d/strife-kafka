package com.strife.system.auth.service.application.domain.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.strife.system.auth.service.application.domain.service.dto.commands.LoggedUserCommand;
import com.strife.system.auth.service.application.domain.service.dto.commands.RegisterCommand;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthResponse;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthTokens;
import com.strife.system.auth.service.application.domain.service.handler.AccountCommandHandler;
import com.strife.system.auth.service.application.domain.service.ports.inputs.service.AuthApplicationService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Validated
@Service
public class AuthApplicationServiceImpl implements AuthApplicationService {

    private final AccountCommandHandler accountCommandHandler;

    public AuthApplicationServiceImpl(AccountCommandHandler accountCommandHandler) {
        this.accountCommandHandler = accountCommandHandler;
    }

    @Override
    public AuthResponse register(RegisterCommand command) {
        return accountCommandHandler.register(command);

    }

    @Override
    public AuthResponse login(LoggedUserCommand command) {
        return accountCommandHandler.login(command);
    }

    @Override
    public AuthTokens refresh(UUID refreshToken) {
        return accountCommandHandler.refresh(refreshToken);
    }

    @Override
    public void logout(UUID refreshToken) {
        accountCommandHandler.logout(refreshToken);
    }

}
