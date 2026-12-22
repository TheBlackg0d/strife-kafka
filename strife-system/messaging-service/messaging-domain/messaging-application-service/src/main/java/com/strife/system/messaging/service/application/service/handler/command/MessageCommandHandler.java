package com.strife.system.messaging.service.application.service.handler.command;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.application.service.dto.command.message.CreateMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.DeleteMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.UpdateMessageCommand;
import com.strife.system.messaging.service.application.service.handler.query.ChannelMemberQueryHandler;
import com.strife.system.messaging.service.application.service.helper.MessageOutboxHelper;
import com.strife.system.messaging.service.application.service.mapper.MessageDataMapper;
import com.strife.system.messaging.service.application.service.port.output.repository.channel.ChannelRepository;
import com.strife.system.messaging.service.application.service.port.output.repository.message.MessageRepository;
import com.strife.system.messaging.service.domain.core.MessageDomainService;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.entity.Message;
import com.strife.system.messaging.service.domain.core.exception.ChannelNotFoundException;
import com.strife.system.messaging.service.domain.core.exception.MessageNotFoundException;
import com.strife.system.messaging.service.domain.core.valueobject.MessageContent;

import lombok.AllArgsConstructor;

/**
 * Message use cases. Each one saves its outbox event in the same transaction as the message
 * change, so the event is published if and only if the change is committed.
 */
@Component
@AllArgsConstructor
public class MessageCommandHandler {

        private final MessageRepository messageRepository;

        private final ChannelRepository channelRepository;

        private final MessageDomainService messageDomainService;

        private final MessageDataMapper messageDataMapper;

        private final MessageOutboxHelper messageOutboxHelper;

        private final ChannelMemberQueryHandler channelMemberQueryHandler;

        @Transactional
        public Message createMessage(CreateMessageCommand createMessageCommand) {
                Channel channel = channelRepository.findById(createMessageCommand.channelId())
                                .orElseThrow(() -> new ChannelNotFoundException("Channel not found"));

                Message message = messageDataMapper.messageCommandToMessage(createMessageCommand);

                // postMessage validates the new message, then initializes it (id, timestamps)
                messageDomainService.postMessage(channel, new UserId(createMessageCommand.sender()), message);

                Message savedMessage = messageRepository.save(message);

                messageOutboxHelper.saveMessagePostedOutboxMessage(
                                messageDataMapper.toMessageEventPayload(savedMessage, senderUsername(savedMessage),
                                                false));

                return savedMessage;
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

                Message savedMessage = messageRepository.save(message);

                messageOutboxHelper.saveMessageEditedOutboxMessage(
                                messageDataMapper.toMessageEventPayload(savedMessage, senderUsername(savedMessage),
                                                true));

                return savedMessage;
        }

        @Transactional
        public void deleteMessage(DeleteMessageCommand deleteMessageCommand) {

                Message message = messageRepository.findById(deleteMessageCommand.messageId())
                                .orElseThrow(() -> new MessageNotFoundException("Message not found"));

                Channel channel = channelRepository.findById(deleteMessageCommand.channelId())
                                .orElseThrow(() -> new ChannelNotFoundException("Channel not found"));

                UserId requester = new UserId(deleteMessageCommand.currentUserId());

                // checks the requester is the sender
                messageDomainService.deleteMessage(requester, channel, message);

                messageRepository.delete(message);

                messageOutboxHelper.saveMessageDeletedOutboxMessage(
                                messageDataMapper.toMessageDeletedEventPayload(message, senderUsername(message)));
        }

        private String senderUsername(Message message) {
                return channelMemberQueryHandler.getChannelMemberById(message.getSenderId().getValue()).getUsername();
        }

}
