package com.strife.system.user.service.domain.core.entity;

import com.strife.system.domain.entity.AggregateRoot;
import com.strife.system.user.service.domain.core.valueobject.RelationshipId;
import com.strife.system.user.service.domain.core.exception.RelationshipDomainException;
import com.strife.system.user.service.domain.core.valueobject.FriendPair;
import com.strife.system.user.service.domain.core.valueobject.RelationshipStatus;

public class Relationship extends AggregateRoot<RelationshipId> {

    private final FriendPair friendPair;

    private RelationshipStatus relationshipStatus;

    public void initRelationship() {

        this.relationshipStatus = RelationshipStatus.PENDING;
    }

    private Relationship(Builder builder) {
        super.setId(builder.relationshipId);
        this.friendPair = builder.friendPair;
        this.relationshipStatus = builder.relationshipStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private RelationshipStatus relationshipStatus;
        private FriendPair friendPair;
        private RelationshipId relationshipId;

        private Builder() {
        }

        public Builder friendPair(FriendPair friendPair) {
            this.friendPair = friendPair;
            return this;
        }

        public Builder relationshipStatus(RelationshipStatus relationshipStatus) {
            this.relationshipStatus = relationshipStatus;
            return this;
        }

        public Builder relationshipId(RelationshipId relationshipId) {
            this.relationshipId = relationshipId;
            return this;
        }

        public Relationship build() {
            return new Relationship(this);
        }
    }

    public FriendPair getFriendPair() {
        return friendPair;
    }

    public RelationshipStatus getRelationshipStatus() {
        return relationshipStatus;
    }

    public void acceptRelationship() {

        if (!this.relationshipStatus.equals(RelationshipStatus.PENDING)) {
            throw new RelationshipDomainException("User cannot be accepted");
        }

        this.relationshipStatus = RelationshipStatus.ACCEPTED;
    }

    public void blockRelationship() {
        if (this.relationshipStatus.equals(RelationshipStatus.BLOCKED)) {
            throw new RelationshipDomainException("User is already blocked");
        }
        this.relationshipStatus = RelationshipStatus.BLOCKED;
    }

    public void unblockRelationship() {
        if (!this.relationshipStatus.equals(RelationshipStatus.BLOCKED)) {
            throw new RelationshipDomainException("User is not blocked");
        }
        this.relationshipStatus = RelationshipStatus.ACCEPTED;
    }

    public void denyRelationship() {
        if (!this.relationshipStatus.equals(RelationshipStatus.PENDING)) {
            throw new RelationshipDomainException("User cannot be denied");
        }

        this.relationshipStatus = RelationshipStatus.DENIED;
    }

    public void removeRelationship() {
        if (this.relationshipStatus.equals(RelationshipStatus.REMOVED)) {
            throw new RelationshipDomainException("Relationship is already removed");
        }

        if (this.relationshipStatus.equals(RelationshipStatus.BLOCKED)) {
            throw new RelationshipDomainException("Cannot remove this user");
        }

        this.relationshipStatus = RelationshipStatus.REMOVED;
    }

}
