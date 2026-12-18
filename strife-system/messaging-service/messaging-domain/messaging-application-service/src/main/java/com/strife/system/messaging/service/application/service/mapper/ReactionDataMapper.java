package com.strife.system.messaging.service.application.service.mapper;

import com.strife.system.messaging.service.application.service.dto.response.reaction.ReactionResponse;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.application.service.dto.command.reaction.AddReactionCommand;
import com.strife.system.messaging.service.application.service.dto.command.reaction.RemoveReactionCommand;
import com.strife.system.messaging.service.domain.core.entity.Message;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;

@Component
public class ReactionDataMapper {

    public Reaction toReaction(AddReactionCommand addReactionCommand) {
        return new Reaction(new UserId(addReactionCommand.currentUserId()), addReactionCommand.reaction());
    }

    public Reaction toReaction(RemoveReactionCommand removeReactionCommand) {
        return new Reaction(new UserId(removeReactionCommand.currentUserId()), removeReactionCommand.reaction());
    }

    public ReactionResponse toReactionResponse(Reaction reaction, Message message) {
        return ReactionResponse.builder()
                .userId(reaction.getUserId().getValue())
                .channelId(message.getChannelId().getValue())
                .messageId(message.getId().getValue())
                .emojie(reaction.getEmoji())
                .build();
    }
}
