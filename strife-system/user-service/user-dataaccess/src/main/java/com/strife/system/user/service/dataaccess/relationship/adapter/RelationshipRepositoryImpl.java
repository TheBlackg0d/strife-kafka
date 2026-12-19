package com.strife.system.user.service.dataaccess.relationship.adapter;

import com.strife.system.user.service.dataaccess.profile.repository.ProfileJpaRepository;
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

    private final ProfileJpaRepository profileJpaRepository;

    public RelationshipRepositoryImpl(RelationshipJpaRepository relationshipJpaRepository,
            RelationshipDataMapper relationshipDataMapper,
            ProfileJpaRepository profileJpaRepository) {
        this.relationshipJpaRepository = relationshipJpaRepository;
        this.relationshipDataMapper = relationshipDataMapper;
        this.profileJpaRepository = profileJpaRepository;
    }

    @Override
    public Optional<Relationship> findById(RelationshipId relationshipId) {
        return relationshipJpaRepository.findById(relationshipId.getValue())
                .map(relationshipDataMapper::relationshipEntityToRelationship);
    }

    @Override
    public Relationship save(Relationship relationship) {
        UUID id = relationship.getId().getValue();
        RelationshipEntity entity = relationshipJpaRepository.findById(id)
                .orElseGet(() -> RelationshipEntity.builder().id(id).build());

        relationshipDataMapper.copyToRelationshipEntity(relationship, entity, profileJpaRepository::getReferenceById);

        RelationshipEntity savedEntity = relationshipJpaRepository.save(entity);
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
    public Optional<Relationship> findBetweenUsers(UUID userId, UUID otherUserId) {
        return relationshipJpaRepository.findBetweenUsers(userId, otherUserId)
                .map(relationshipDataMapper::relationshipEntityToRelationship);
    }

}
