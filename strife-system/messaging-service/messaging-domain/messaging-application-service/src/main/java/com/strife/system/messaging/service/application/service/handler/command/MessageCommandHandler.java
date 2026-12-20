package com.strife.system.messaging.service.application.service.handler.command;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.application.service.dto.command.message.CreateMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.DeleteMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.UpdateMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.reaction.AddReactionCommand;
import com.strife.system.messaging.service.application.service.dto.command.reaction.RemoveReactionCommand;
import com.strife.system.messaging.service.application.service.port.output.repository.reaction.ReactionRepository;
import com.strife.system.messaging.service.application.service.mapper.MessageDataMapper;
import com.strife.system.messaging.service.application.service.mapper.ReactionDataMapper;
import com.strife.system.messaging.service.application.service.port.output.repository.channel.ChannelRepository;
import com.strife.system.messaging.service.application.service.port.output.repository.message.MessageRepository;
import com.strife.system.messaging.service.domain.core.MessageDomainService;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.entity.Message;
import com.strife.system.messaging.service.domain.core.event.message.MessageDeletedEvent;
import com.strife.system.messaging.service.domain.core.event.message.MessagePostedEvent;
import com.strife.system.messaging.service.domain.core.event.reaction.ReactionAddedEvent;
import com.strife.system.messaging.service.domain.core.event.reaction.ReactionRemovedEvent;
import com.strife.system.messaging.service.domain.core.exception.ChannelNotFoundException;
import com.strife.system.messaging.service.domain.core.exception.MessageNotFoundException;
import com.strife.system.messaging.service.domain.core.valueobject.MessageContent;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class MessageCommandHandler {

        private final MessageRepository messageRepository;

        private final ChannelRepository channelRepository;

        private final ReactionRepository reactionRepository;

        private final MessageDomainService messageDomainService;

        private final MessageDataMapper messageDataMapper;

        private final ReactionDataMapper reactionDataMapper;

        @Transactional
        public Message createMessage(CreateMessageCommand createMessageCommand) {
                Channel channel = channelRepository.findById(createMessageCommand.channelId())
                                .orElseThrow(() -> new ChannelNotFoundException("Channel not found"));

                Message message = messageDataMapper.messageCommandToMessage(createMessageCommand);

                message.initializeMessage();
                message.validateMessage();

                MessagePostedEvent messagePostedEvent = messageDomainService.postMessage(
                                channel, new UserId(createMessageCommand.sender()),
                                message);

                return messageRepository.save(message);

        }

        @Transactional
        public Message updateMessage(UpdateMessageCommand updateMessageCommand) {
                Message message = messageRepository.findById(updateMessageCommand.messageId())
                                .orElseThrow(() -> new MessageNotFoundException("Message not found"));

                Channel channel = channelRepository.findById(updateMessageCommand.channelId())
                                .orElseThrow(() -> new ChannelNotFoundException("Channel not found"));

                UserId requester = new UserId(updateMessageCommand.currentUserId());

                MessageContent newContent = updateMessageCommand.media() == null
                                ? message.getContent().withText(updateMessageCommand.content())
                                : messageDataMapper.toMessageContent(updateMessageCommand);

                messageDomainService.editMessage(requester, channel, message, newContent);

                return messageRepository.save(message);
        }

        @Transactional
        public void deleteMessage(DeleteMessageCommand deleteMessageCommand) {

                Message message = messageRepository.findById(deleteMessageCommand.messageId())
                                .orElseThrow(() -> new MessageNotFoundException("Message not found"));

                Channel channel = channelRepository.findById(deleteMessageCommand.channelId())
                                .orElseThrow(() -> new ChannelNotFoundException("Channel not found"));

                UserId requester = new UserId(deleteMessageCommand.currentUserId());

                message.checkCanDelete(requester);

                MessageDeletedEvent messageDeletedEvent = messageDomainService.deleteMessage(requester, channel,
                                message);

                messageRepository.delete(message);
        }

}
