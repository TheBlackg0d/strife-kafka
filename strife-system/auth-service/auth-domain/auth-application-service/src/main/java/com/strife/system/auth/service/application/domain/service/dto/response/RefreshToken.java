package com.strife.system.auth.service.application.domain.service.dto.response;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record RefreshToken(
        @NotNull UUID refreshToken,
        @NotNull UUID accountId) {

}
