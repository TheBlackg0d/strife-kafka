package com.strife.system.user.service.domain.core;

import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipCreatedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipAcceptedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipRemovedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipBlockedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipUnblockedEvent;

public interface RelationshipDomainService {

    RelationshipCreatedEvent sendFriendRequest(Relationship relationship);

    RelationshipAcceptedEvent acceptFriendRequest(Relationship relationship);

    RelationshipRemovedEvent removeFriend(Relationship relationship);

    RelationshipBlockedEvent blockUser(Relationship relationship);

    RelationshipUnblockedEvent unblockUser(Relationship relationship);
}
