package com.strife.system.messaging.service.application.service.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.dto.response.channel.ChannelDetailsResponse;
import com.strife.system.messaging.service.application.service.dto.response.channel.ChannelResponse;
import com.strife.system.messaging.service.application.service.dto.response.message.MessageResponse;
import com.strife.system.messaging.service.application.service.dto.response.user.UserResponse;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelType;

@Component
public class ChannelDataMapper {

    public ChannelResponse channelToChannelResponse(Channel channel) {
        return ChannelResponse.builder()
                .id(channel.getId().getValue())
                .channelTitle(channel.getChannelName().getValue())
                .ownerId(channel.getOwner().getUserId().getValue())
                .memberCount(channel.getMembers().size())
                .type(channel.getChannelType())
                .guildId(channel.getGuildId().getValue())
                .build();
    }

}
