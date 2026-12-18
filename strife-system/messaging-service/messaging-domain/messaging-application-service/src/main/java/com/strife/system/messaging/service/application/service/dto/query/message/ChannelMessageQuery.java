package com.strife.system.messaging.service.application.service.dto.query.message;

import java.util.UUID;

public record ChannelMessageQuery(UUID channelId, UUID currentUserId) {
}
