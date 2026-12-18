package com.strife.system.user.service.domain.core.entity;

import com.strife.system.domain.entity.AggregateRoot;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.domain.valueobject.Username;
import com.strife.system.user.service.domain.core.valueobject.StatusPreference;
import com.strife.system.user.service.domain.core.exception.ProfileDomainException;
import com.strife.system.user.service.domain.core.valueobject.DmPrivacy;
import com.strife.system.user.service.domain.core.valueobject.ProfileInfo;

public class Profile extends AggregateRoot<UserId> {

    private final Username username;

    private StatusPreference statusPreference;

    private ProfileInfo profileInfo;

    private DmPrivacy dmPrivacy;

    private Profile(Builder builder) {
        super.setId(builder.userId);
        this.username = builder.username;
        this.statusPreference = builder.statusPreference;
        this.profileInfo = builder.profileInfo;
        this.dmPrivacy = builder.dmPrivacy;
    }

    public void initializeProfile() {
        this.statusPreference = StatusPreference.ONLINE;
        this.dmPrivacy = DmPrivacy.FRIENDS;

        this.profileInfo = new ProfileInfo(null, null);
    }

    public void validateInitialProfile() {
        if (getId() == null)
            throw new ProfileDomainException("Profile id is required");
        username.notEmpty();
    }

    public void validateUpdate() {
        profileInfo.validate();
        if (statusPreference == null)
            throw new ProfileDomainException("Status preference is required");
        if (dmPrivacy == null)
            throw new ProfileDomainException("DM privacy is required");
    }

    public void changeStatusPreference(StatusPreference statusPreference) {
        this.statusPreference = statusPreference;
    }

    public void changeDmPrivacy(DmPrivacy dmPrivacy) {
        this.dmPrivacy = dmPrivacy;
    }

    public void changeProfileInfo(ProfileInfo profileInfo) {
        this.profileInfo = profileInfo;
    }

    public Username getUsername() {
        return username;
    }

    public StatusPreference getStatusPreference() {
        return statusPreference;
    }

    public ProfileInfo getProfileInfo() {
        return profileInfo;
    }

    public DmPrivacy getDmPrivacy() {
        return dmPrivacy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Username username;
        private StatusPreference statusPreference;
        private ProfileInfo profileInfo;
        private DmPrivacy dmPrivacy;
        private UserId userId;

        private Builder() {
        }

        public Builder username(Username username) {
            this.username = username;
            return this;
        }

        public Builder statusPreference(StatusPreference statusPreference) {
            this.statusPreference = statusPreference;
            return this;
        }

        public Builder profileInfo(ProfileInfo profileInfo) {
            this.profileInfo = profileInfo;
            return this;
        }

        public Builder dmPrivacy(DmPrivacy dmPrivacy) {
            this.dmPrivacy = dmPrivacy;
            return this;
        }

        public Builder userId(UserId userId) {
            this.userId = userId;
            return this;
        }

        public Profile build() {
            return new Profile(this);
        }
    }

}
