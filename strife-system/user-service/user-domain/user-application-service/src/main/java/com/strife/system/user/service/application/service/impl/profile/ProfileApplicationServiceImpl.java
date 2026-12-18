package com.strife.system.user.service.application.service.impl.profile;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.strife.system.user.service.application.service.dto.commands.profile.ProfileQuery;
import com.strife.system.user.service.application.service.dto.commands.profile.UpdateProfileCommand;
import com.strife.system.user.service.application.service.dto.response.profile.ProfileResponse;
import com.strife.system.user.service.application.service.handler.query.ProfileQueryHandler;
import com.strife.system.user.service.application.service.mapper.ProfileDataMapper;
import com.strife.system.user.service.application.service.handler.command.ProfileCommandHandler;
import com.strife.system.user.service.application.service.ports.inputs.service.ProfileApplicationService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@Service
@Validated
@AllArgsConstructor
public class ProfileApplicationServiceImpl implements ProfileApplicationService {

    private final ProfileQueryHandler profileQueryHandler;
    private final ProfileCommandHandler profileCommandHandler;
    private final ProfileDataMapper profileDataMapper;

    @Override
    public ProfileResponse getProfileById(@Valid ProfileQuery profileQuery) {
        return profileDataMapper.toProfileResponse(profileQueryHandler.getProfileById(profileQuery.userId()));
    }

    @Override
    public ProfileResponse updateProfile(@Valid UpdateProfileCommand updateProfileCommand) {
        return profileDataMapper.toProfileResponse(profileCommandHandler.updateProfile(updateProfileCommand));
    }

}
