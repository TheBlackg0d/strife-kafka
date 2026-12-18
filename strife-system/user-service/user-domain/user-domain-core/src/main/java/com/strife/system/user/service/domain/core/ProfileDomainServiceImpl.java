package com.strife.system.user.service.domain.core;

import com.strife.system.user.service.domain.core.entity.Profile;

public class ProfileDomainServiceImpl implements ProfileDomainService {
    @Override
    public void updateProfile(Profile profile, Profile updatedProfile) {
        profile.changeProfileInfo(updatedProfile.getProfileInfo());
        profile.changeStatusPreference(updatedProfile.getStatusPreference());
        profile.changeDmPrivacy(updatedProfile.getDmPrivacy());
        profile.validateUpdate();
    }

    @Override
    public void createProfile(Profile profile) {
        profile.validateInitialProfile();
        profile.initializeProfile();
    }
}
