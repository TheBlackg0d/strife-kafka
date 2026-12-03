package com.strife.system.user.service.application.service.dto.response.relationship;

import com.strife.system.user.service.domain.core.valueobject.RelationshipStatus;

import lombok.Builder;

@Builder
public record RelationshipResponse(RelationshipStatus status, FriendResponse user, FriendResponse friend) {

}
