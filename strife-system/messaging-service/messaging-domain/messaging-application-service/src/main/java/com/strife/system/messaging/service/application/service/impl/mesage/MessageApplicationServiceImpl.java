package com.strife.system.messaging.service.application.service.impl.mesage;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.strife.system.messaging.service.application.service.dto.command.message.CreateMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.DeleteMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.UpdateMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.reaction.AddReactionCommand;
import com.strife.system.messaging.service.application.service.dto.command.reaction.RemoveReactionCommand;
import com.strife.system.messaging.service.application.service.dto.query.message.ChannelMessageQuery;
import com.strife.system.messaging.service.application.service.dto.response.message.MessageResponse;
import com.strife.system.messaging.service.application.service.dto.response.reaction.ReactionResponse;
import com.strife.system.messaging.service.application.service.handler.command.MessageCommandHandler;
import com.strife.system.messaging.service.application.service.handler.query.ChannelMemberQueryHandler;
import com.strife.system.messaging.service.application.service.handler.query.MessageQueryHandler;
import com.strife.system.messaging.service.application.service.helper.MessageHelper;
import com.strife.system.messaging.service.application.service.mapper.ChannelMemberDataMapper;
import com.strife.system.messaging.service.application.service.mapper.MessageDataMapper;
import com.strife.system.messaging.service.application.service.mapper.ReactionDataMapper;
import com.strife.system.messaging.service.application.service.port.input.service.MessageApplicationService;

import com.strife.system.messaging.service.domain.core.entity.Message;

import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
@Validated
public class MessageApplicationServiceImpl implements MessageApplicationService {

        private final MessageCommandHandler messageCommandHandler;

        private final MessageQueryHandler messageQueryHandler;

        private final ChannelMemberQueryHandler channelMemberQueryHandler;

        private final MessageDataMapper messageDataMapper;

        private final ReactionDataMapper reactionDataMapper;

        private final ChannelMemberDataMapper channelMemberDataMapper;

        private final MessageHelper messageHelper;

        @Override
        @Transactional
        public MessageResponse updateMessage(UpdateMessageCommand updateMessageCommand) {
                Message message = messageCommandHandler.updateMessage(updateMessageCommand);
                ChannelMember user = channelMemberQueryHandler.getChannelMemberById(message.getSenderId().getValue());

                List<ReactionResponse> reactions = message.getReactions().stream()
                                .map(it -> reactionDataMapper.toReactionResponse(it, message))
                                .toList();

                return messageDataMapper.messageToMessageResponse(message, channelMemberDataMapper.toUserResponse(user),
                                reactions);
        }

        @Override
        @Transactional
        public List<MessageResponse> getMessagesByChannelId(ChannelMessageQuery channelMessageQuery) {
                List<Message> messages = messageQueryHandler.getMessagesByChannelId(channelMessageQuery.channelId());
                return messages.stream().map(messageHelper::buildMessageResponse).toList();
        }

        @Override
        @Transactional
        public MessageResponse createMessage(CreateMessageCommand createMessageCommand) {
                Message message = messageCommandHandler.createMessage(createMessageCommand);
                ChannelMember user = channelMemberQueryHandler.getChannelMemberById(message.getSenderId().getValue());

                List<ReactionResponse> reactions = message.getReactions().stream()
                                .map(it -> reactionDataMapper.toReactionResponse(it, message))
                                .toList();

                return messageDataMapper.messageToMessageResponse(message, channelMemberDataMapper.toUserResponse(user),
                                reactions);
        }

        @Override
        public void deleteMessage(@Valid DeleteMessageCommand deleteMessageCommand) {
                messageCommandHandler.deleteMessage(deleteMessageCommand);
        }

        @Override
        public void removeReaction(@Valid RemoveReactionCommand removeReactionCommand) {
                messageCommandHandler.removeReaction(removeReactionCommand);
        }

        @Override
        public void addReaction(@Valid AddReactionCommand addReactionCommand) {
                messageCommandHandler.addReaction(addReactionCommand);
        }

}
