package com.strife.system.messaging.service.application.service.dto.command.message;

import java.util.UUID;

public record UpdateMessageMediaCommand(UUID fileId, String contentType, String fileName) {

}
