package com.strife.system.user.service.application.service.dto.commands.profile;

import java.util.UUID;

import com.strife.system.user.service.domain.core.valueobject.DmPrivacy;
import com.strife.system.user.service.domain.core.valueobject.StatusPreference;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Full replacement of the editable profile fields (PUT semantics): a null bio or
 * avatarUrl clears it. The username is owned by auth-service and is not editable here.
 */
public record UpdateProfileCommand(
                @NotNull UUID profileId,
                @Size(max = 160) String bio,
                @Size(max = 2048) String avatarUrl,
                @NotNull StatusPreference statusPreference,
                @NotNull DmPrivacy dmPrivacy) {

}
