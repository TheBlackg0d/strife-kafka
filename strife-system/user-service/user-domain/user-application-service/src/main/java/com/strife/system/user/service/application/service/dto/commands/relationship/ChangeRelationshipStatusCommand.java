package com.strife.system.user.service.application.service.dto.commands.relationship;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record ChangeRelationshipStatusCommand(@NotNull UUID currentUserId, @NotNull UUID userId) {

}
