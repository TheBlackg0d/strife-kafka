package com.strife.system.messaging.service.application.service.mapper;

import java.util.List;
import com.strife.system.messaging.service.application.service.dto.response.reaction.ReactionResponse;

import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.dto.command.message.CreateMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.CreateMessageMediaCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.UpdateMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.UpdateMessageMediaCommand;
import com.strife.system.messaging.service.application.service.dto.response.message.MessageResponse;
import com.strife.system.messaging.service.application.service.dto.response.user.UserResponse;
import com.strife.system.messaging.service.domain.core.entity.Message;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelId;
import com.strife.system.messaging.service.domain.core.valueobject.MessageContent;
import com.strife.system.messaging.service.domain.core.valueobject.MessageMedia;
import com.strife.system.messaging.service.application.service.dto.response.message.MessageMediaAttachment;

@Component
public class MessageDataMapper {

    public MessageResponse messageToMessageResponse(Message message, UserResponse user,
            List<ReactionResponse> reactions) {
        return MessageResponse.builder()
                .id(message.getId().getValue())
                .content(message.getContent().getText())
                .media(message.getContent().getMedia().stream().map(this::toMessageMediaResponse).toList())
                .channelId(message.getChannelId().getValue())
                .createdAt(message.getCreatedAt())
                .updatedAt(message.getUpdatedAt())
                .user(user)
                .reactions(reactions)
                .build();
    }

    public Message messageCommandToMessage(CreateMessageCommand createMessageCommand) {
        return Message.builder()
                .content(toMessageContent(createMessageCommand))
                .channelId(new ChannelId(createMessageCommand.channelId()))
                .build();
    }

    public Message messageCommandToMessage(UpdateMessageCommand updateMessageCommand) {
        return Message.builder()
                .content(toMessageContent(updateMessageCommand))
                .channelId(new ChannelId(updateMessageCommand.channelId()))
                .build();
    }

    public MessageContent toMessageContent(CreateMessageCommand command) {
        List<MessageMedia> media = command.media() == null ? List.of()
                : command.media().stream().map(this::toMessageMedia).toList();
        return new MessageContent(command.content(), media);
    }

    public MessageContent toMessageContent(UpdateMessageCommand command) {
        List<MessageMedia> media = command.media() == null ? List.of()
                : command.media().stream().map(this::toMessageMedia).toList();
        return new MessageContent(command.content(), media);
    }

    private MessageMedia toMessageMedia(UpdateMessageMediaCommand updateMessageMediaCommand) {
        return new MessageMedia(updateMessageMediaCommand.contentType(), updateMessageMediaCommand.fileName());
    }

    private MessageMedia toMessageMedia(CreateMessageMediaCommand createMessageMediaCommand) {
        return new MessageMedia(createMessageMediaCommand.contentType(), createMessageMediaCommand.fileName());
    }

    private MessageMediaAttachment toMessageMediaResponse(MessageMedia messageMedia) {
        return new MessageMediaAttachment(messageMedia.getContentType(), messageMedia.getUrl());
    }

}
