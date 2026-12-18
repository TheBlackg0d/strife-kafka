package com.strife.system.messaging.service.application.service.dto.query.channel;

import java.util.UUID;

public record DmChannelQuery(UUID currentUser, UUID friendId) {

}
