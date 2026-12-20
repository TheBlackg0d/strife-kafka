package com.strife.system.messaging.service.dataaccess.channel.mapper;

import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.strife.system.messaging.service.dataaccess.channel.entity.ChannelEntity;
import com.strife.system.messaging.service.dataaccess.member.mapper.ChannelMemberDataAccessMapper;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelId;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelName;
import com.strife.system.messaging.service.domain.core.valueobject.DmKey;
import com.strife.system.messaging.service.domain.core.valueobject.GuildId;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class ChannelDataAccessMapper {

    private ChannelMemberDataAccessMapper mapper;

    public Channel toChannelDomain(ChannelEntity channelEntity) {
        return Channel.builder()
                .channelId(new ChannelId(channelEntity.getId()))
                .channelName(new ChannelName(channelEntity.getName()))
                .channelType(channelEntity.getType())
                .dmKey(new DmKey(channelEntity.getDmKey()))
                .guildId(new GuildId(channelEntity.getGuildId()))
                .members(toChannelMemberDomainList(channelEntity))
                .owner(mapper.toChannelMemberDomain(channelEntity.getOwner()))
                .showChannel(channelEntity.isShowChannel())
                .build();
    }

    public ChannelEntity toChannelEntity(Channel channel) {
        return ChannelEntity.builder()
                .id(channel.getId().getValue())
                .name(channel.getChannelName().getValue())
                .type(channel.getChannelType())
                .dmKey(channel.getDmKey().getDmKey())
                .guildId(channel.getGuildId().getValue())
                .members(channel.getMembers().stream()
                        .map(mapper::toChannelMemberEntity)
                        .collect(Collectors.toList()))
                .owner(mapper.toChannelMemberEntity(channel.getOwner()))
                .showChannel(channel.isShowChannel())
                .build();
    }

    private Set<ChannelMember> toChannelMemberDomainList(ChannelEntity channelEntity) {
        return channelEntity.getMembers().stream()
                .map(mapper::toChannelMemberDomain)
                .collect(Collectors.toSet());
    }
}
