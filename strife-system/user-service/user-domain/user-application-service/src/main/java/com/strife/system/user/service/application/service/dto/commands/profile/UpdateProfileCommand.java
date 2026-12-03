package com.strife.system.user.service.application.service.dto.commands.profile;

import java.util.UUID;
import jakarta.validation.constraints.NotNull;

public record UpdateProfileCommand(
        @NotNull UUID profileId,
        @NotNull String username,
        @NotNull String email,
        @NotNull String bio,
        @NotNull String avatarUrl) {

}
