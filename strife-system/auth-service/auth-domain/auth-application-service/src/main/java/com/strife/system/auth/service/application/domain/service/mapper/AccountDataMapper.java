package com.strife.system.auth.service.application.domain.service.mapper;

import com.strife.system.auth.service.application.domain.service.dto.commands.RegisterCommand;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthResponse;
import com.strife.system.auth.service.application.domain.service.dto.response.UserResponse;
import com.strife.system.auth.service.domain.core.entity.Account;
import com.strife.system.auth.service.domain.core.valueobject.Username;
import com.strife.system.auth.service.domain.core.valueobject.Password;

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

}
