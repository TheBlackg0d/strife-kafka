package com.strife.system.messaging.service.application.service.impl.reaction;

import com.strife.system.messaging.service.application.service.port.input.service.ReactionApplicationService;

import org.springframework.stereotype.Service;

import com.strife.system.messaging.service.application.service.dto.command.reaction.AddReactionCommand;
import com.strife.system.messaging.service.application.service.dto.command.reaction.RemoveReactionCommand;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
@AllArgsConstructor
public class ReactionApplicationServiceImpl implements ReactionApplicationService {

    @Override
    public void removeReaction(@Valid RemoveReactionCommand removeReactionCommand) {
        // Implementation here
    }

    @Override
    public void addReaction(@Valid AddReactionCommand addReactionCommand) {

    }
}
