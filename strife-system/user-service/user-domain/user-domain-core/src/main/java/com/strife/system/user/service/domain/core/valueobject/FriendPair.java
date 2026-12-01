package com.strife.system.user.service.domain.core.valueobject;

import java.util.UUID;

public class FriendPair {

    private UUID user;

    private UUID friend;

    public FriendPair(UUID user, UUID friend) {
        this.user = user;
        this.friend = friend;
    }

    public UUID getUser() {
        return user;
    }

    public UUID getFriend() {
        return friend;
    }

}
