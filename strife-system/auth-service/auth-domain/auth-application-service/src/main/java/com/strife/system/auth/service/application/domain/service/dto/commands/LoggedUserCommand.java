package com.strife.system.auth.service.application.domain.service.dto.commands;

import jakarta.validation.constraints.NotNull;

public record LoggedUserCommand(
        @NotNull String username, @NotNull String password) {

}