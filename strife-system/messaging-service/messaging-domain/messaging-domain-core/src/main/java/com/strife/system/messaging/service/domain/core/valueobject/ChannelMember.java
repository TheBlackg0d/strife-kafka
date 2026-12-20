package com.strife.system.messaging.service.domain.core.valueobject;

import com.strife.system.domain.valueobject.UserId;

import java.util.Objects;

public class ChannelMember {

    private UserId userId;

    private String username;

    private DmPrivacy dmPrivacy;

    public ChannelMember(UserId userId, String username, DmPrivacy dmPrivacy) {
        this.userId = userId;
        this.username = username;
        this.dmPrivacy = dmPrivacy;
    }

    public UserId getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public DmPrivacy getDmPrivacy() {
        return dmPrivacy;
    }

    public boolean acceptsDmFrom(UserId other, Relationship relationship) {
        if (relationship.isBlocked()) {
            return false;
        }
        return dmPrivacy == DmPrivacy.EVERYONE || (dmPrivacy == DmPrivacy.FRIENDS && relationship.isFriend());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        ChannelMember that = (ChannelMember) o;
        return Objects.equals(userId, that.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }

}
