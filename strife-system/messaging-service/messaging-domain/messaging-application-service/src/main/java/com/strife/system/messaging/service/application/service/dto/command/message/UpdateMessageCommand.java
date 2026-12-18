package com.strife.system.messaging.service.application.service.dto.command.message;

import lombok.Builder;
import java.util.List;
import java.util.UUID;

@Builder
public record UpdateMessageCommand(UUID currentUserId, UUID messageId, UUID channelId, String content,
        List<UpdateMessageMediaCommand> media) {

}
