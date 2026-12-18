package com.strife.system.user.service.application.service.handler.command;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.user.service.application.service.dto.commands.profile.UpdateProfileCommand;
import com.strife.system.user.service.application.service.dto.event.AccountRegisteredMessage;
import com.strife.system.user.service.application.service.mapper.ProfileDataMapper;
import com.strife.system.user.service.domain.core.exception.ProfileNotFoundException;
import com.strife.system.user.service.application.service.ports.outputs.repository.ProfileRepository;
import com.strife.system.user.service.domain.core.ProfileDomainService;
import com.strife.system.user.service.domain.core.entity.Profile;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@AllArgsConstructor
@Slf4j
public class ProfileCommandHandler {

    private final ProfileRepository profileRepository;

    private final ProfileDomainService profileDomainService;

    private final ProfileDataMapper profileDataMapper;

    @Transactional
    public Profile updateProfile(UpdateProfileCommand command) {
        Profile profile = profileRepository.findById(command.profileId())
                .orElseThrow(() -> new ProfileNotFoundException("Profile not found with id: " + command.profileId()));

        Profile updatedProfile = profileDataMapper.toProfile(command);

        profileDomainService.updateProfile(profile, updatedProfile);

        return profileRepository.save(profile);
    }

    @Transactional
    public Profile createProfile(AccountRegisteredMessage message) {
        if (profileRepository.findById(message.accountId()).isPresent()) {
            log.info("Profile {} already exists, skipping", message.accountId());
            return null;
        }

        Profile profile = profileDataMapper.toProfile(message);
        profileDomainService.createProfile(profile);
        return profileRepository.save(profile);
    }
}
