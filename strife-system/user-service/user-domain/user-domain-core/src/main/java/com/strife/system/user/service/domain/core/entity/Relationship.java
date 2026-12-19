package com.strife.system.user.service.domain.core.entity;

import java.util.Set;
import java.util.UUID;

import com.strife.system.domain.entity.AggregateRoot;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.user.service.domain.core.valueobject.RelationshipId;
import com.strife.system.user.service.domain.core.exception.RelationshipDomainException;
import com.strife.system.user.service.domain.core.valueobject.RelationshipStatus;

public class Relationship extends AggregateRoot<RelationshipId> {

    private UserId requestor;

    private UserId receiver;

    private UserId statusInitiator;

    private RelationshipStatus relationshipStatus;


    public static Relationship newFriendRequest(UserId requestor, UserId receiver) {
        Relationship relationship = builder()
                .relationshipId(new RelationshipId(UUID.randomUUID()))
                .build();
        relationship.markPending(requestor, receiver);
        return relationship;
    }

   
    public void requestAgain(UserId requestor, UserId receiver) {
        if (!validUserId(requestor) || !validUserId(receiver)) {
            throw new RelationshipDomainException("Users do not belong to this relationship");
        }
        if (!this.relationshipStatus.equals(RelationshipStatus.DENIED)
                && !this.relationshipStatus.equals(RelationshipStatus.REMOVED)) {
            throw new RelationshipDomainException(
                    "Friend request cannot be sent while relationship is " + this.relationshipStatus);
        }
        markPending(requestor, receiver);
    }

    private void markPending(UserId requestor, UserId receiver) {
        notSameUser(requestor, receiver);
        this.requestor = requestor;
        this.receiver = receiver;
        this.relationshipStatus = RelationshipStatus.PENDING;
        this.statusInitiator = requestor;
    }

    private Relationship(Builder builder) {
        super.setId(builder.relationshipId);
        this.requestor = builder.requestor;
        this.receiver = builder.receiver;
        this.relationshipStatus = builder.relationshipStatus;
        this.statusInitiator = builder.statusInitiator;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private RelationshipStatus relationshipStatus;
        private UserId requestor;
        private UserId receiver;
        private RelationshipId relationshipId;
        private UserId statusInitiator;

        private Builder() {
        }

        public Builder requestor(UserId requestor) {
            this.requestor = requestor;
            return this;
        }

        public Builder receiver(UserId receiver) {
            this.receiver = receiver;
            return this;
        }

        public Builder relationshipStatus(RelationshipStatus relationshipStatus) {
            this.relationshipStatus = relationshipStatus;
            return this;
        }

        public Builder statusInitiator(UserId statusInitiator) {
            this.statusInitiator = statusInitiator;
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

    public UserId getRequestor() {
        return requestor;
    }

    public UserId getReceiver() {
        return receiver;
    }

    public UserId getStatusInitiator() {
        return statusInitiator;
    }

    public RelationshipStatus getRelationshipStatus() {
        return relationshipStatus;
    }

    public void acceptRelationship(UserId userId) {

        if (!this.relationshipStatus.equals(RelationshipStatus.PENDING) || !this.receiver.equals(userId)) {
            throw new RelationshipDomainException("User cannot be accepted");
        }

        this.relationshipStatus = RelationshipStatus.ACCEPTED;
        this.statusInitiator = this.receiver;
    }

    public void blockRelationship(UserId userId) {
        if (this.relationshipStatus.equals(RelationshipStatus.BLOCKED) || !validUserId(userId)) {
            throw new RelationshipDomainException("User cant be blocked");
        }
        this.relationshipStatus = RelationshipStatus.BLOCKED;
        this.statusInitiator = userId;
    }

    public void unblockRelationship(UserId userId) {
        if (!this.relationshipStatus.equals(RelationshipStatus.BLOCKED) || !this.statusInitiator.equals(userId)) {
            throw new RelationshipDomainException("User is not blocked");
        }
        this.relationshipStatus = RelationshipStatus.REMOVED;
        this.statusInitiator = userId;
    }

    public void denyRelationship(UserId userId) {
        if (!this.relationshipStatus.equals(RelationshipStatus.PENDING) || !this.receiver.equals(userId)) {
            throw new RelationshipDomainException("User cannot be denied");
        }

        this.relationshipStatus = RelationshipStatus.DENIED;
        this.statusInitiator = this.receiver;

    }

    public void removeRelationship(UserId userId) {
        if (!this.relationshipStatus.equals(RelationshipStatus.ACCEPTED)
                || !validUserId(userId)) {
            throw new RelationshipDomainException("Cannot remove this user");
        }

        this.relationshipStatus = RelationshipStatus.REMOVED;
        this.statusInitiator = userId;

    }

    public Boolean isFriend(UserId userId) {
        return this.relationshipStatus.equals(RelationshipStatus.ACCEPTED) && validUserId(userId);
    }

    public UserId getOtherUserId(UserId userId) {
        if (!validUserId(userId)) {
            throw new RelationshipDomainException("Invalid user");
        }
        return userId.equals(requestor) ? receiver : requestor;
    }

    public boolean isPendingRequestApproval(UserId userId) {
        return this.relationshipStatus.equals(RelationshipStatus.PENDING)
                && validUserId(userId)
                && this.receiver.equals(userId);
    }

    public boolean isPendingRequestSent(UserId userId) {
        return this.relationshipStatus.equals(RelationshipStatus.PENDING)
                && validUserId(userId)
                && this.requestor.equals(userId);
    }

    public Boolean isBlocked(UserId userId) {
        return this.relationshipStatus.equals(RelationshipStatus.BLOCKED)
                && validUserId(userId)
                && this.statusInitiator.equals(userId);
    }

    private boolean validUserId(UserId userId) {
        return Set.of(receiver, requestor).contains(userId);
    }

    private static void notSameUser(UserId requestor, UserId receiver) {
        if (requestor.equals(receiver)) {
            throw new RelationshipDomainException("Requestor and receiver cannot be the same");
        }
    }

}
