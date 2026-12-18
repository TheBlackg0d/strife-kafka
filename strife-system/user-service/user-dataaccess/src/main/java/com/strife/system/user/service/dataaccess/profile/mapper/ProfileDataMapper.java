package com.strife.system.user.service.dataaccess.profile.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.domain.valueobject.Username;
import com.strife.system.user.service.dataaccess.profile.entity.ProfileEntity;
import com.strife.system.user.service.domain.core.entity.Profile;
import com.strife.system.user.service.domain.core.valueobject.ProfileInfo;

@Component
public class ProfileDataMapper {

    public Profile profileEntityToProfile(ProfileEntity profileEntity) {
        return Profile.builder()
                .userId(new UserId(profileEntity.getId()))
                .username(new Username(profileEntity.getUsername()))
                .profileInfo(profileEntityToProfileInfo(profileEntity))
                .dmPrivacy(profileEntity.getDmPrivacy())
                .statusPreference(profileEntity.getStatusPreference())
                .build();
    }

    /** Builds a new, not yet persisted entity (version null, so JPA inserts it). */
    public ProfileEntity profileToProfileEntity(Profile profile) {
        ProfileEntity profileEntity = ProfileEntity.builder()
                .id(profile.getId().getValue())
                .username(profile.getUsername().getName())
                .build();
        copyEditableFields(profile, profileEntity);
        return profileEntity;
    }

    /**
     * Copies the fields a profile may change onto an existing entity. id, username
     * and version are left as they are, so optimistic locking keeps working.
     */
    public void copyEditableFields(Profile profile, ProfileEntity profileEntity) {
        profileEntity.setAvatarUrl(profile.getProfileInfo().getAvatarUrl());
        profileEntity.setBio(profile.getProfileInfo().getBio());
        profileEntity.setDmPrivacy(profile.getDmPrivacy());
        profileEntity.setStatusPreference(profile.getStatusPreference());
    }

    private ProfileInfo profileEntityToProfileInfo(ProfileEntity profileEntity) {
        return new ProfileInfo(profileEntity.getAvatarUrl(), profileEntity.getBio());
    }
}
