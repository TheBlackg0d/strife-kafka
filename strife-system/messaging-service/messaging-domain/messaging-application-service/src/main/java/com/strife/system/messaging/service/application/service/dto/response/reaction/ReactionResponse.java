package com.strife.system.messaging.service.application.service.dto.response.reaction;

import java.util.UUID;

import lombok.Builder;

@Builder
public record ReactionResponse(UUID userId, UUID messageId, UUID channelId, String emojie) {

}
