package com.strife.system.auth.service.application.domain.service.ports.inputs.service;

import java.util.UUID;

import com.strife.system.auth.service.application.domain.service.dto.commands.LoggedUserCommand;
import com.strife.system.auth.service.application.domain.service.dto.commands.RegisterCommand;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthResponse;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthTokens;

import jakarta.validation.Valid;

public interface AuthApplicationService {

    AuthResponse register(@Valid RegisterCommand command);

    AuthResponse login(@Valid LoggedUserCommand command);

    AuthTokens refresh(@Valid UUID refreshToken);

    void logout(UUID refreshToken);
}
