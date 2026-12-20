package com.strife.system.messaging.service.application.service.handler.command;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.domain.valueobject.UserId;

import com.strife.system.messaging.service.application.service.mapper.ReactionDataMapper;
import com.strife.system.messaging.service.application.service.port.output.repository.channel.ChannelRepository;
import com.strife.system.messaging.service.application.service.port.output.repository.message.MessageRepository;
import com.strife.system.messaging.service.application.service.port.output.repository.reaction.ReactionRepository;
import com.strife.system.messaging.service.application.service.dto.command.reaction.AddReactionCommand;
import com.strife.system.messaging.service.application.service.dto.command.reaction.RemoveReactionCommand;
import com.strife.system.messaging.service.domain.core.MessageDomainService;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.entity.Message;
import com.strife.system.messaging.service.domain.core.event.reaction.ReactionAddedEvent;
import com.strife.system.messaging.service.domain.core.event.reaction.ReactionRemovedEvent;
import com.strife.system.messaging.service.domain.core.exception.ChannelNotFoundException;
import com.strife.system.messaging.service.domain.core.exception.MessageNotFoundException;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Component
public class ReactionCommandHandler {

    private final MessageRepository messageRepository;

    private final ChannelRepository channelRepository;

    private final ReactionRepository reactionRepository;

    private final MessageDomainService messageDomainService;

    private final ReactionDataMapper reactionDataMapper;

    @Transactional
    public void addReaction(AddReactionCommand addReactionCommand) {
        Message message = messageRepository.findById(addReactionCommand.messageId())
                .orElseThrow(() -> new MessageNotFoundException("Message not found"));

        Channel channel = channelRepository.findById(addReactionCommand.channelId())
                .orElseThrow(() -> new ChannelNotFoundException("Channel not found"));

        UserId requester = new UserId(addReactionCommand.currentUserId());

        ReactionAddedEvent reactionAddedEvent = messageDomainService.addReaction(requester, channel, message,
                reactionDataMapper.toReaction(addReactionCommand));

        reactionRepository.saveReaction(reactionAddedEvent.getMessageId().getValue(),
                reactionAddedEvent.getReaction());
    }

    @Transactional
    public void removeReaction(RemoveReactionCommand removeReactionCommand) {
        Message message = messageRepository.findById(removeReactionCommand.messageId())
                .orElseThrow(() -> new MessageNotFoundException("Message not found"));

        Channel channel = channelRepository.findById(removeReactionCommand.channelId())
                .orElseThrow(() -> new ChannelNotFoundException("Channel not found"));

        UserId requester = new UserId(removeReactionCommand.currentUserId());

        ReactionRemovedEvent reactionRemovedEvent = messageDomainService.removeReaction(requester, channel,
                message,
                reactionDataMapper.toReaction(removeReactionCommand));

        reactionRepository.removeReaction(reactionRemovedEvent.getMessageId().getValue(),
                reactionRemovedEvent.getReaction());
    }
}
