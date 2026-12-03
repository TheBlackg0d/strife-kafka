package com.strife.system.user.service.domain.core;

import java.util.List;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipCreatedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipDeclinedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipAcceptedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipRemovedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipBlockedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipUnblockedEvent;

public interface RelationshipDomainService {

    RelationshipCreatedEvent sendFriendRequest(Relationship relationship, UserId requestor, UserId receiver);

    RelationshipAcceptedEvent acceptFriendRequest(Relationship relationship, UserId currentUserId);

    RelationshipRemovedEvent removeFriend(Relationship relationship, UserId currentUserId);

    RelationshipBlockedEvent blockUser(Relationship relationship, UserId currentUserId);

    RelationshipUnblockedEvent unblockUser(Relationship relationship, UserId currentUserId);

    RelationshipDeclinedEvent denyFriendRequest(Relationship relationship, UserId currentUserId);
}
