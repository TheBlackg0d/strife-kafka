package com.strife.system.user.service.application.service.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.user.service.application.service.dto.response.relationship.FriendResponse;
import com.strife.system.user.service.domain.core.entity.Profile;

@Component
public class ProfileDataMapper {

    public FriendResponse profileToFriendResponse(Profile profile) {
        return new FriendResponse(profile.getId().getValue(), profile.getUsername().getName());
    }
}
