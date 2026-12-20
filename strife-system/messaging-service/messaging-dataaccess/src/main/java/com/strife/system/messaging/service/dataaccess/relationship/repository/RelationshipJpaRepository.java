package com.strife.system.messaging.service.dataaccess.relationship.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.strife.system.messaging.service.dataaccess.relationship.entity.RelationshipEntity;
import com.strife.system.messaging.service.domain.core.valueobject.RelationshipStatus;

public interface RelationshipJpaRepository extends JpaRepository<RelationshipEntity, UUID> {

    @Query("""
            SELECT r FROM RelationshipEntity r
            WHERE (r.userId = :userId AND r.otherUserId = :otherUserId)
               OR (r.userId = :otherUserId AND r.otherUserId = :userId)
            """)
    Optional<RelationshipEntity> findBetween(@Param("userId") UUID userId,
            @Param("otherUserId") UUID otherUserId);

    @Query("""
            SELECT r FROM RelationshipEntity r
            WHERE r.status = :status
              AND (r.userId = :userId OR r.otherUserId = :userId)
            """)
    List<RelationshipEntity> findAllByUserIdAndStatus(@Param("userId") UUID userId,
            @Param("status") RelationshipStatus status);
}
