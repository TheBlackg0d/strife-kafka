package com.strife.system.messaging.service.application.service.dto.command.channel;

import java.util.Set;
import java.util.UUID;

public record CreateGroupDmCommand(UUID currentUserId, String name, Set<UUID> memberIds) {

}
