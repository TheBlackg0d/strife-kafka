package com.strife.system.user.service.domain.core;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import com.strife.system.domain.constant.DomainConstants;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipAcceptedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipBlockedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipCreatedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipDeclinedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipRemovedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipUnblockedEvent;

public class RelationshipDomainServiceImpl implements RelationshipDomainService {

    @Override
    public RelationshipCreatedEvent sendFriendRequest(Relationship relationship, UserId requestor, UserId receiver) {
        relationship.initRelationship(requestor, receiver);
        return new RelationshipCreatedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public RelationshipAcceptedEvent acceptFriendRequest(Relationship relationship, UserId userId) {
        relationship.acceptRelationship(userId);
        return new RelationshipAcceptedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public RelationshipRemovedEvent removeFriend(Relationship relationship, UserId userId) {
        relationship.removeRelationship(userId);
        return new RelationshipRemovedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public RelationshipBlockedEvent blockUser(Relationship relationship, UserId userId) {
        relationship.blockRelationship(userId);
        return new RelationshipBlockedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public RelationshipUnblockedEvent unblockUser(Relationship relationship, UserId userId) {
        relationship.unblockRelationship(userId);
        return new RelationshipUnblockedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public RelationshipDeclinedEvent denyFriendRequest(Relationship relationship, UserId userId) {
        relationship.denyRelationship(userId);
        return new RelationshipDeclinedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

}
