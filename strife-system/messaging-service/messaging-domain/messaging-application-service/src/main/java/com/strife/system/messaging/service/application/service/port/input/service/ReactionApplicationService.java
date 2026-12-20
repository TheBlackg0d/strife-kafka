package com.strife.system.messaging.service.application.service.port.input.service;

import com.strife.system.messaging.service.application.service.dto.command.reaction.AddReactionCommand;
import com.strife.system.messaging.service.application.service.dto.command.reaction.RemoveReactionCommand;

import jakarta.validation.Valid;

public interface ReactionApplicationService {

    void removeReaction(@Valid RemoveReactionCommand removeReactionCommand);

    void addReaction(@Valid AddReactionCommand addReactionCommand);
}
