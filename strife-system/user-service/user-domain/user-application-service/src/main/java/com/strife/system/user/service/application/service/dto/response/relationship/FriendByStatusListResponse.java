package com.strife.system.user.service.application.service.dto.response.relationship;

import java.util.HashMap;
import java.util.List;

import com.strife.system.user.service.application.service.entity.FriendListFilter;

public class FriendByStatusListResponse extends HashMap<FriendListFilter, List<FriendResponse>> {

    public void addFriendInAllStatus(List<FriendResponse> friends) {
        this.put(FriendListFilter.ALL, friends);
    }

    public void addFriendInBlockedStatus(List<FriendResponse> friends) {
        this.put(FriendListFilter.BLOCKED, friends);
    }

    public void addFriendInReceivedStatus(List<FriendResponse> friends) {
        this.put(FriendListFilter.PENDING_FRIEND_REQUEST_RECEIVED, friends);
    }

    public void addFriendInSentStatus(List<FriendResponse> friends) {
        this.put(FriendListFilter.PENDING_FRIEND_REQUEST_SENT, friends);
    }

}
