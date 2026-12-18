package com.strife.system.user.service.domain.core.valueobject;

import com.strife.system.user.service.domain.core.exception.ProfileDomainException;

public class ProfileInfo {

    private static final int MAX_BIO_LENGTH = 160;

    private String avatarUrl;

    private String bio;

    public ProfileInfo(String avatarUrl, String bio) {
        this.avatarUrl = avatarUrl;
        this.bio = bio;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public String getBio() {
        return bio;
    }

    public void validate() {
        if (bio != null && bio.length() > MAX_BIO_LENGTH) {
            throw new ProfileDomainException("Bio must be at most " + MAX_BIO_LENGTH + " characters");
        }
    }
}
