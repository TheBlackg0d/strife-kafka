package com.strife.system.user.service.dataaccess.profile.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.user.service.dataaccess.profile.entity.ProfileEntity;
import com.strife.system.user.service.domain.core.entity.Profile;
import com.strife.system.user.service.domain.core.valueobject.ProfileInfo;

@Component
public class ProfileDataMapper {

    public Profile profileEntityToProfile(ProfileEntity profileEntity) {
        return Profile.builder()
                .userId(new UserId(profileEntity.getId()))
                .profileInfo(profileEntityToProfileInfo(profileEntity))
                .dmPrivacy(profileEntity.getDmPrivacy())
                .statusPreference(profileEntity.getStatusPreference())
                .build();
    }

    public ProfileEntity profileToProfileEntity(Profile profile) {
        return ProfileEntity.builder()
                .id(profile.getId().getValue())
                .avatarUrl(profile.getProfileInfo().getAvatarUrl())
                .bio(profile.getProfileInfo().getBio())
                .dmPrivacy(profile.getDmPrivacy())
                .statusPreference(profile.getStatusPreference())
                .build();
    }

    private ProfileInfo profileEntityToProfileInfo(ProfileEntity profileEntity) {
        return new ProfileInfo(profileEntity.getAvatarUrl(), profileEntity.getBio());
    }
}
