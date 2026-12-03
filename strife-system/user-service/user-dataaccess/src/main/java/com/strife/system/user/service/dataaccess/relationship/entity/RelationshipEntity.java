package com.strife.system.user.service.dataaccess.relationship.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

import com.strife.system.user.service.dataaccess.profile.entity.ProfileEntity;
import com.strife.system.user.service.domain.core.valueobject.RelationshipStatus;

@Entity
@Table(name = "relationship")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RelationshipEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requester_id", nullable = false)
    private ProfileEntity requester;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_id", nullable = false)
    private ProfileEntity receiver;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_initiator_id")
    private ProfileEntity statusInitiator;

    @Enumerated(EnumType.STRING)
    private RelationshipStatus relationshipStatus;

    @Version
    private Long version;

}
