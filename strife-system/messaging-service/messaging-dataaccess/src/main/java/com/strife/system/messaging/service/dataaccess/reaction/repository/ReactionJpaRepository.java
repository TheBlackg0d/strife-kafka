package com.strife.system.messaging.service.dataaccess.reaction.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.strife.system.messaging.service.dataaccess.reaction.entity.ReactionEntity;

import jakarta.transaction.Transactional;

public interface ReactionJpaRepository extends JpaRepository<ReactionEntity, UUID> {

    List<ReactionEntity> findAllByMessageId(UUID messageId);

    @Modifying
    @Query("""
            DELETE FROM ReactionEntity r
            WHERE r.message.id = :messageId
              AND r.user.id = :userId
              AND r.emoji = :emoji
            """)
    void deleteReaction(@Param("messageId") UUID messageId,
            @Param("userId") UUID userId,
            @Param("emoji") String emoji);
}
