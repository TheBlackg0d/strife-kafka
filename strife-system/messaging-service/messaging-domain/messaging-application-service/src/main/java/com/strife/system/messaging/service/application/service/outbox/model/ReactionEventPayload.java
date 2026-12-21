package com.strife.system.messaging.service.application.service.outbox.model;

import java.util.UUID;

public record ReactionEventPayload(
        UUID messageId,
        UUID userId,
        UUID channelId,
        UUID reactionId,
        String emoji) {

}
