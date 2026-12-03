package com.strife.system.user.service.dataaccess.relationship.adapter;

import com.strife.system.user.service.dataaccess.relationship.entity.RelationshipEntity;
import com.strife.system.user.service.dataaccess.relationship.mapper.RelationshipDataMapper;
import com.strife.system.user.service.dataaccess.relationship.repository.RelationshipJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.user.service.application.service.ports.outputs.repository.RelationshipRepository;
import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.valueobject.RelationshipId;

@Component
public class RelationshipRepositoryImpl implements RelationshipRepository {

    private final RelationshipJpaRepository relationshipJpaRepository;

    private final RelationshipDataMapper relationshipDataMapper;

    public RelationshipRepositoryImpl(RelationshipJpaRepository relationshipJpaRepository,
            RelationshipDataMapper relationshipDataMapper) {
        this.relationshipJpaRepository = relationshipJpaRepository;
        this.relationshipDataMapper = relationshipDataMapper;
    }

    @Override
    public Optional<Relationship> findById(RelationshipId relationshipId) {
        return relationshipJpaRepository.findById(relationshipId.getValue())
                .map(relationshipDataMapper::relationshipEntityToRelationship);
    }

    @Override
    public Relationship save(Relationship relationship) {

        RelationshipEntity savedEntity = relationshipJpaRepository.save(
                relationshipDataMapper.relationshipToRelationshipEntity(relationship));
        return relationshipDataMapper.relationshipEntityToRelationship(savedEntity);
    }

    @Override
    public List<Relationship> findAllByUserId(UUID userId) {
        return relationshipJpaRepository.findAllByUserId(userId)
                .stream()
                .map(relationshipDataMapper::relationshipEntityToRelationship)
                .toList();
    }

    @Override
    public Optional<Relationship> findByReceiverIdAndSenderId(UUID receiverId, UUID senderId) {
        return relationshipJpaRepository.findByReceiverIdAndRequesterId(receiverId, senderId)
                .map(relationshipDataMapper::relationshipEntityToRelationship);
    }

}
