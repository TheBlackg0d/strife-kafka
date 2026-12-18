package com.strife.system.messaging.service.application.service.dto.command.message;

import java.util.List;
import java.util.UUID;

public record CreateMessageCommand(UUID sender, UUID channelId, String content, List<CreateMessageMediaCommand> media) {

}
