package com.strife.system.messaging.service.domain.core.valueobject;

import java.util.Objects;

import com.strife.system.domain.valueobject.UserId;

/**
 * Read-only snapshot of the relationship between two users, as seen by
 * messaging.
 * The source of truth lives in user-service; BLOCKED means either user blocked
 * the other.
 */
public final class Relationship {

    private final UserId userId;

    private final UserId otherUserId;

    private final RelationshipStatus status;

    public Relationship(UserId userId, UserId otherUserId, RelationshipStatus status) {
        this.userId = Objects.requireNonNull(userId, "userId");
        this.otherUserId = Objects.requireNonNull(otherUserId, "otherUserId");
        this.status = Objects.requireNonNull(status, "status");
    }

    public static Relationship none(UserId userId, UserId otherUserId) {
        return new Relationship(userId, otherUserId, RelationshipStatus.NONE);
    }

    public boolean isFriend() {
        return status == RelationshipStatus.FRIEND;
    }

    public boolean isBlocked() {
        return status == RelationshipStatus.BLOCKED;
    }

    public boolean isBetween(UserId a, UserId b) {
        return (userId.equals(a) && otherUserId.equals(b)) || (userId.equals(b) && otherUserId.equals(a));
    }

    public boolean involves(UserId user) {
        return userId.equals(user) || otherUserId.equals(user);
    }

    public UserId getUserId() {
        return userId;
    }

    public UserId getOtherUserId() {
        return otherUserId;
    }

    public RelationshipStatus getStatus() {
        return status;
    }

    public UserId getFriendId(UserId user) {
        if (userId.equals(user)) {
            return otherUserId;
        } else if (otherUserId.equals(user)) {
            return userId;
        } else {
            throw new IllegalArgumentException("User is not part of this relationship");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Relationship that = (Relationship) o;
        return isBetween(that.userId, that.otherUserId) && status == that.status;
    }

    @Override
    public int hashCode() {
        return userId.hashCode() + otherUserId.hashCode() + 31 * status.hashCode();
    }

}
