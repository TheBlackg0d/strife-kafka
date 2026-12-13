package com.strife.system.messaging.service.domain.core.valueobject;

import com.strife.system.domain.valueobject.UserId;

import java.util.Objects;

public class ChannelMember {

    private UserId userId;

    private DmPrivacy dmPrivacy;

    public ChannelMember(UserId userId, DmPrivacy dmPrivacy) {
        this.userId = userId;
        this.dmPrivacy = dmPrivacy;
    }

    public UserId getUserId() {
        return userId;
    }

    public boolean acceptsDmFrom(UserId other, boolean areFriends) {
        return dmPrivacy == DmPrivacy.EVERYONE || (dmPrivacy == DmPrivacy.FRIENDS && areFriends);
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
