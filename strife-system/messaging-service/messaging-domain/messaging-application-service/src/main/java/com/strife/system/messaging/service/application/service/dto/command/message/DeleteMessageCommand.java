package com.strife.system.messaging.service.application.service.dto.command.message;

import java.util.UUID;

public record DeleteMessageCommand(UUID messageId, UUID currentUserId, UUID channelId) {
}
