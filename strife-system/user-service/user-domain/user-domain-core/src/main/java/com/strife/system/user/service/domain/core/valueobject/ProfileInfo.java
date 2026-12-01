package com.strife.system.user.service.domain.core.valueobject;

public class ProfileInfo {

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
}
