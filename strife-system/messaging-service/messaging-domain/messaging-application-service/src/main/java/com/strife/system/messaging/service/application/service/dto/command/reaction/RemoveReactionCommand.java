package com.strife.system.messaging.service.application.service.dto.command.reaction;

import java.util.UUID;

public record RemoveReactionCommand(UUID channelId, UUID messageId, UUID currentUserId, String reaction) {

}
