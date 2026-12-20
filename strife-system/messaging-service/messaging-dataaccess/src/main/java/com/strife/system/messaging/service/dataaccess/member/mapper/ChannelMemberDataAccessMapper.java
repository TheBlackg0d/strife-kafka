package com.strife.system.messaging.service.dataaccess.member.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.dataaccess.member.entity.MemberSettingsEntity;

import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;

@Component
public class ChannelMemberDataAccessMapper {

    public ChannelMember toChannelMemberDomain(MemberSettingsEntity memberSettingsEntity) {
        return new ChannelMember(new UserId(memberSettingsEntity.getUserId()), memberSettingsEntity.getUsername(),
                memberSettingsEntity.getDmPrivacy());
    }

    public MemberSettingsEntity toChannelMemberEntity(ChannelMember channelMember) {
        return MemberSettingsEntity.builder()
                .userId(channelMember.getUserId().getValue())
                .username(channelMember.getUsername())
                .dmPrivacy(channelMember.getDmPrivacy())
                .build();
    }

}
