package com.strife.system.messaging.service.dataaccess.relationship.entity;

import java.util.UUID;

import com.strife.system.messaging.service.domain.core.valueobject.RelationshipStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Messaging-only copy of a relationship, kept in sync from user-service
 * events.
 * The id is user-service's relationship id, so replaying an event updates the
 * same row. User ids are plain columns, without foreign keys, because events
 * can arrive before the user replica rows exist.
 */
@Entity
@Table(name = "relationship", uniqueConstraints = {
        @UniqueConstraint(name = "relationship_pair_unique", columnNames = { "user_id", "other_user_id" })
}, indexes = {
        @Index(name = "idx_relationship_other_user", columnList = "other_user_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RelationshipEntity {

    @Id
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "other_user_id", nullable = false)
    private UUID otherUserId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RelationshipStatus status;
}
