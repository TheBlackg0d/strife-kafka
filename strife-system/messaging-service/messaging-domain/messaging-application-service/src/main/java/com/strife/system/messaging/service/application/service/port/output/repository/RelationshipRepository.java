package com.strife.system.messaging.service.application.service.port.output.repository;

import java.util.List;
import java.util.UUID;

import com.strife.system.messaging.service.domain.core.valueobject.Relationship;

/**
 * Read-only view of user relationships owned by user-service.
 * Backed by a local replica kept up to date from user-service events.
 */
public interface RelationshipRepository {

    /**
     * Relationship between the two users, in either direction.
     * Returns a NONE relationship when nothing is stored.
     */
    Relationship findBetween(UUID userId, UUID otherUserId);

    List<Relationship> findFriendsOf(UUID userId);

}
