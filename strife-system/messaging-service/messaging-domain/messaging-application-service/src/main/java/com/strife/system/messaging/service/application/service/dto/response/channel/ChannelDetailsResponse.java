package com.strife.system.messaging.service.application.service.dto.response.channel;

import java.util.List;
import com.strife.system.messaging.service.application.service.dto.response.message.MessageResponse;

public record ChannelDetailsResponse(ChannelResponse channel, List<MessageResponse> messages) {

}
// UserDTO currentUser,
// List<UserDTO> participants, boolean isGroupChannel, List<UserDTO> friends