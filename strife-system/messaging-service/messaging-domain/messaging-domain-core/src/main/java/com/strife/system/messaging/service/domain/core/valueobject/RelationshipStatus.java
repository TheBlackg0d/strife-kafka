package com.strife.system.messaging.service.domain.core.valueobject;

/**
 * Messaging's view of a relationship between two users.
 * Mapped from user-service statuses: ACCEPTED -> FRIEND, BLOCKED -> BLOCKED, anything else -> NONE.
 */
public enum RelationshipStatus {
    NONE,
    FRIEND,
    BLOCKED
}
