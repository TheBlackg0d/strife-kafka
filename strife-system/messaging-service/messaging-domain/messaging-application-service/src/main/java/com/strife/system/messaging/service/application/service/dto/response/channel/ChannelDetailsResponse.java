package com.strife.system.messaging.service.application.service.dto.response.channel;

import java.util.List;
import com.strife.system.messaging.service.application.service.dto.response.message.MessageResponse;
import com.strife.system.messaging.service.application.service.dto.response.user.UserResponse;

import lombok.Builder;

@Builder
public record ChannelDetailsResponse(
                ChannelResponse channel,
                List<MessageResponse> messages,
                UserResponse currentUser,
                List<UserResponse> participants,
                boolean isGroupChannel,
                List<UserResponse> friends) {

}