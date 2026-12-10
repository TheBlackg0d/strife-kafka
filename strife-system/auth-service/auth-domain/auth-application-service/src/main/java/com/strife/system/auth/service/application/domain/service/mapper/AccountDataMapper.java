package com.strife.system.auth.service.application.domain.service.mapper;

import com.strife.system.auth.service.application.domain.service.dto.commands.RegisterCommand;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthResponse;
import com.strife.system.auth.service.application.domain.service.dto.response.UserResponse;
import com.strife.system.auth.service.application.domain.service.outbox.model.AccountCreatedEventPayload;
import com.strife.system.auth.service.domain.core.entity.Account;
import com.strife.system.auth.service.domain.core.event.AccountCreatedEvent;
import com.strife.system.auth.service.domain.core.valueobject.Password;
import com.strife.system.domain.valueobject.Username;

import java.util.UUID;

import org.springframework.stereotype.Component;

@Component
public class AccountDataMapper {

    public Account registerCommandToAccount(RegisterCommand registerCommand) {
        return Account.builder()
                .username(new Username(registerCommand.username()))
                .password(new Password(registerCommand.password(), registerCommand.confirmPassword()))
                .build();
    }

    public AuthResponse accountToAuthResponse(Account account, UUID refreshToken, String jwtToken) {
        return new AuthResponse(refreshToken, jwtToken, accountToUserResponse(account));
    }

    public UserResponse accountToUserResponse(Account account) {
        return new UserResponse(account.getId().getValue(), account.getUsername().getName());
    }

    public AccountCreatedEventPayload accountCreatedEventToAccountCreatedEventPayload(
            AccountCreatedEvent accountCreatedEvent) {
        return AccountCreatedEventPayload.builder()
                .accountId(accountCreatedEvent.getAccount().getId().getValue())
                .username(accountCreatedEvent.getAccount().getUsername().getName())
                .createdAt(accountCreatedEvent.getCreatedAt())
                .build();
    }

}
