package com.strife.system.user.service.dataaccess.relationship.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.strife.system.user.service.dataaccess.relationship.entity.RelationshipEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RelationshipJpaRepository extends JpaRepository<RelationshipEntity, UUID> {

    @Query("SELECT r FROM RelationshipEntity r WHERE r.receiver.id = :userId OR r.requester.id = :userId")
    List<RelationshipEntity> findAllByUserId(@Param("userId") UUID userId);

    @Query("SELECT r FROM RelationshipEntity r "
            + "WHERE (r.requester.id = :userId AND r.receiver.id = :otherUserId) "
            + "OR (r.requester.id = :otherUserId AND r.receiver.id = :userId)")
    Optional<RelationshipEntity> findBetweenUsers(@Param("userId") UUID userId,
            @Param("otherUserId") UUID otherUserId);
}
