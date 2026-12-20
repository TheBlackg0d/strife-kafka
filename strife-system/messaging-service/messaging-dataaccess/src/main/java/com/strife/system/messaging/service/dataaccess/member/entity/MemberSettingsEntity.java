package com.strife.system.messaging.service.dataaccess.member.entity;

import com.strife.system.messaging.service.domain.core.valueobject.DmPrivacy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

/**
 * Messaging-only copy of a user's DM settings, kept in sync from user-service
 * events.
 * The id is the user's id; no row means the user still has the default setting.
 */
@Entity
@Table(name = "member_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberSettingsEntity {

    @Id
    @Column(name = "user_id")
    private UUID userId;

    private String username;

    @Enumerated(EnumType.STRING)
    @Column(name = "dm_privacy", nullable = false)
    private DmPrivacy dmPrivacy;
}
