package com.strife.system.messaging.service.dataaccess.relationship.adapter;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.application.service.port.output.repository.RelationshipRepository;
import com.strife.system.messaging.service.dataaccess.relationship.mapper.RelationshipDataAccessMapper;
import com.strife.system.messaging.service.dataaccess.relationship.repository.RelationshipJpaRepository;
import com.strife.system.messaging.service.domain.core.valueobject.Relationship;
import com.strife.system.messaging.service.domain.core.valueobject.RelationshipStatus;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class RelationshipRepositoryImpl implements RelationshipRepository {

    private final RelationshipDataAccessMapper relationshipDataAccessMapper;

    private final RelationshipJpaRepository relationshipJpaRepository;

    @Override
    public Relationship findBetween(UUID userId, UUID otherUserId) {
        return relationshipJpaRepository.findBetween(userId, otherUserId)
                .map(relationshipDataAccessMapper::toRelationshipDomain)
                .orElseGet(() -> Relationship.none(new UserId(userId), new UserId(otherUserId)));
    }

    @Override
    public List<Relationship> findFriendsOf(UUID userId) {
        return relationshipJpaRepository.findAllByUserIdAndStatus(userId, RelationshipStatus.FRIEND)
                .stream()
                .map(relationshipDataAccessMapper::toRelationshipDomain)
                .toList();
    }
}
