package com.strife.system.messaging.service.application.service.mapper;

import org.springframework.stereotype.Component;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;
import com.strife.system.messaging.service.application.service.dto.response.user.UserResponse;

@Component
public class ChannelMemberDataMapper {

    public UserResponse toUserResponse(ChannelMember channelMember) {
        return new UserResponse(channelMember.getUserId().getValue(), channelMember.getUsername());
    }
}
