package com.strife.system.auth.service.application.domain.service.dto.commands;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record RegisterCommand(
        @NotNull @Min(3) @Max(15) String username,
        @NotNull String password,
        @NotNull String confirmPassword) {

}
