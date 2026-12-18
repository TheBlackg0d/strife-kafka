package com.strife.system.user.service.application.service.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.domain.valueobject.Username;
import com.strife.system.user.service.application.service.dto.commands.profile.UpdateProfileCommand;
import com.strife.system.user.service.application.service.dto.event.AccountRegisteredMessage;
import com.strife.system.user.service.application.service.dto.response.relationship.FriendResponse;
import com.strife.system.user.service.application.service.dto.response.profile.ProfileResponse;
import com.strife.system.user.service.domain.core.entity.Profile;
import com.strife.system.user.service.domain.core.valueobject.ProfileInfo;

@Component
public class ProfileDataMapper {

    public FriendResponse profileToFriendResponse(Profile profile) {
        return new FriendResponse(profile.getId().getValue(), profile.getUsername().getName());
    }

    public ProfileResponse toProfileResponse(Profile profile) {
        return ProfileResponse.builder()
                .id(profile.getId().getValue())
                .username(profile.getUsername().getName())
                .bio(profile.getProfileInfo().getBio())
                .avatarUrl(profile.getProfileInfo().getAvatarUrl())
                .statusPreference(profile.getStatusPreference())
                .dmPrivacy(profile.getDmPrivacy())
                .build();
    }

    public Profile toProfile(UpdateProfileCommand command) {
        return Profile.builder()
                .userId(new UserId(command.profileId()))
                .profileInfo(toProfileInfo(command))
                .statusPreference(command.statusPreference())
                .dmPrivacy(command.dmPrivacy())
                .build();
    }

    public Profile toProfile(AccountRegisteredMessage message) {
        return Profile.builder()
                .userId(new UserId(message.accountId()))
                .username(new Username(message.username()))
                .build();
    }

    private ProfileInfo toProfileInfo(UpdateProfileCommand command) {
        return new ProfileInfo(command.avatarUrl(), command.bio());
    }

}
