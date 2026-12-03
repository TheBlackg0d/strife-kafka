package com.strife.system.user.service.application.service.ports.outputs.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.valueobject.RelationshipId;

public interface RelationshipRepository {

    Optional<Relationship> findById(RelationshipId relationshipId);

    Relationship save(Relationship relationship);

    List<Relationship> findAllByUserId(UUID userId);

    Optional<Relationship> findByReceiverIdAndSenderId(UUID receiverId, UUID senderId);
}
