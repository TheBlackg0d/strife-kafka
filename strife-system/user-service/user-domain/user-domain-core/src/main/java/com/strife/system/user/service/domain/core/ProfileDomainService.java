package com.strife.system.user.service.domain.core;

import com.strife.system.user.service.domain.core.entity.Profile;

public interface ProfileDomainService {

    void updateProfile(Profile profile, Profile updatedProfile);

    void createProfile(Profile profile);
}
