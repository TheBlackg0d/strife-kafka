package com.strife.system.user.service.application.service.handler.query;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.user.service.application.service.ports.outputs.repository.ProfileRepository;
import com.strife.system.user.service.domain.core.entity.Profile;
import com.strife.system.user.service.domain.core.exception.ProfileNotFoundException;

@Component
public class ProfileQueryHandler {

    private final ProfileRepository profileRepository;

    public ProfileQueryHandler(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Transactional(readOnly = true)
    public Profile getProfileById(UUID profileId) {
        return profileRepository.findById(profileId)
                .orElseThrow(() -> new ProfileNotFoundException("Profile not found with id: " + profileId));
    }

}
