package com.strife.system.messaging.service.dataaccess.channel.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.EnumType;

import com.strife.system.common.user.dataaccess.entity.UserEntity;
import com.strife.system.messaging.service.dataaccess.member.entity.MemberSettingsEntity;
import com.strife.system.messaging.service.dataaccess.message.entity.MessageEntity;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelType;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "channel", uniqueConstraints = @UniqueConstraint(name = "uq_channel_dm_key", columnNames = "dm_key"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChannelEntity {

    @Id
    private UUID id;

    @Enumerated(EnumType.STRING)
    private ChannelType type;

    private String name;

    private String dmKey;

    @Column(nullable = true)
    private UUID guildId;

    private boolean showChannel = true;

    @Column(nullable = true)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private MemberSettingsEntity owner;

    @OneToMany(mappedBy = "channel", fetch = FetchType.LAZY)
    private List<MessageEntity> messages;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "channel_members", joinColumns = @JoinColumn(name = "channel_id"), inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<MemberSettingsEntity> members;
}
