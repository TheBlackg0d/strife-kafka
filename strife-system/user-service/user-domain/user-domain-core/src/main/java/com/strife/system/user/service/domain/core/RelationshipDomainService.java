package com.strife.system.user.service.domain.core;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipChangedEvent;

public interface RelationshipDomainService {

    RelationshipChangedEvent sendFriendRequest(UserId requestor, UserId receiver);

    RelationshipChangedEvent resendFriendRequest(Relationship relationship, UserId requestor, UserId receiver);

    RelationshipChangedEvent acceptFriendRequest(Relationship relationship, UserId currentUserId);

    RelationshipChangedEvent removeFriend(Relationship relationship, UserId currentUserId);

    RelationshipChangedEvent blockUser(Relationship relationship, UserId currentUserId);

    RelationshipChangedEvent unblockUser(Relationship relationship, UserId currentUserId);

    RelationshipChangedEvent denyFriendRequest(Relationship relationship, UserId currentUserId);
}
