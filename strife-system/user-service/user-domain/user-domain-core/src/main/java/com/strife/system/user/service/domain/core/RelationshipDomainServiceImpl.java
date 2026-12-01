package com.strife.system.user.service.domain.core;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import com.strife.system.domain.constant.DomainConstants;

import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipAcceptedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipBlockedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipCreatedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipRemovedEvent;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipUnblockedEvent;

public class RelationshipDomainServiceImpl implements RelationshipDomainService {

    @Override
    public RelationshipCreatedEvent sendFriendRequest(Relationship relationship) {
        relationship.initRelationship();
        return new RelationshipCreatedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public RelationshipAcceptedEvent acceptFriendRequest(Relationship relationship) {
        relationship.acceptRelationship();
        return new RelationshipAcceptedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public RelationshipRemovedEvent removeFriend(Relationship relationship) {
        relationship.removeRelationship();
        return new RelationshipRemovedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public RelationshipBlockedEvent blockUser(Relationship relationship) {
        relationship.blockRelationship();
        return new RelationshipBlockedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public RelationshipUnblockedEvent unblockUser(Relationship relationship) {
        relationship.unblockRelationship();
        return new RelationshipUnblockedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

}
