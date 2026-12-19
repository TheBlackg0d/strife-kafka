package com.strife.system.user.service.domain.core;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import com.strife.system.domain.constant.DomainConstants;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipChangedEvent;

public class RelationshipDomainServiceImpl implements RelationshipDomainService {

    @Override
    public RelationshipChangedEvent sendFriendRequest(UserId requestor, UserId receiver) {
        return changed(Relationship.newFriendRequest(requestor, receiver));
    }

    @Override
    public RelationshipChangedEvent resendFriendRequest(Relationship relationship, UserId requestor, UserId receiver) {
        relationship.requestAgain(requestor, receiver);
        return changed(relationship);
    }

    @Override
    public RelationshipChangedEvent acceptFriendRequest(Relationship relationship, UserId userId) {
        relationship.acceptRelationship(userId);
        return changed(relationship);
    }

    @Override
    public RelationshipChangedEvent removeFriend(Relationship relationship, UserId userId) {
        relationship.removeRelationship(userId);
        return changed(relationship);
    }

    @Override
    public RelationshipChangedEvent blockUser(Relationship relationship, UserId userId) {
        relationship.blockRelationship(userId);
        return changed(relationship);
    }

    @Override
    public RelationshipChangedEvent unblockUser(Relationship relationship, UserId userId) {
        relationship.unblockRelationship(userId);
        return changed(relationship);
    }

    @Override
    public RelationshipChangedEvent denyFriendRequest(Relationship relationship, UserId userId) {
        relationship.denyRelationship(userId);
        return changed(relationship);
    }

    private RelationshipChangedEvent changed(Relationship relationship) {
        return new RelationshipChangedEvent(relationship, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

}
