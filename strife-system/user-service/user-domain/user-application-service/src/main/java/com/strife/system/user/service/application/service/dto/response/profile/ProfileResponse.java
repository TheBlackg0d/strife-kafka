package com.strife.system.user.service.application.service.dto.response.profile;

import java.util.UUID;

import com.strife.system.user.service.domain.core.valueobject.DmPrivacy;
import com.strife.system.user.service.domain.core.valueobject.StatusPreference;

import lombok.Builder;

@Builder
public record ProfileResponse(UUID id, String username, String bio, String avatarUrl,
                StatusPreference statusPreference, DmPrivacy dmPrivacy) {

}
