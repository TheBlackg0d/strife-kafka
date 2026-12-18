package com.strife.system.messaging.service.application.service.dto.command.reaction;

import java.util.UUID;

/**
 * AddReactionCommand
 */
public record AddReactionCommand(UUID channelId, UUID messageId, UUID currentUserId, String reaction) {

}
