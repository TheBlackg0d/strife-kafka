package com.strife.system.messaging.service.application.service.dto.command.channel;

import java.util.UUID;

public record CreateDmCommand(UUID memberId, UUID currentUserId) {

}
