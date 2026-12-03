package com.strife.system.user.service.application.service.ports.inputs.service;

import jakarta.validation.Valid;

import com.strife.system.user.service.application.service.dto.commands.profile.ProfileQuery;
import com.strife.system.user.service.application.service.dto.commands.profile.UpdateProfileCommand;
import com.strife.system.user.service.application.service.dto.response.profile.ProfileResponse;

public interface ProfileApplicationService {

    ProfileResponse getProfileById(@Valid ProfileQuery profileQuery);

    ProfileResponse updateProfile(@Valid UpdateProfileCommand updateProfileCommand);
}
