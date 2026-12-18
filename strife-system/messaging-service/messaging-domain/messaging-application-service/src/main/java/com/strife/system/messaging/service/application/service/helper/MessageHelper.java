package com.strife.system.messaging.service.application.service.helper;

import java.util.List;
import com.strife.system.messaging.service.application.service.mapper.ChannelMemberDataMapper;
import com.strife.system.messaging.service.application.service.mapper.MessageDataMapper;
import com.strife.system.messaging.service.application.service.mapper.ReactionDataMapper;

import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.dto.response.message.MessageResponse;
import com.strife.system.messaging.service.application.service.dto.response.reaction.ReactionResponse;
import com.strife.system.messaging.service.application.service.handler.query.ChannelMemberQueryHandler;

import com.strife.system.messaging.service.domain.core.entity.Message;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class MessageHelper {

    private final ChannelMemberQueryHandler channelMemberQueryHandler;
    private final MessageDataMapper messageDataMapper;
    private final ChannelMemberDataMapper channelMemberDataMapper;
    private final ReactionDataMapper reactionDataMapper;

    public MessageResponse buildMessageResponse(Message message) {
        ChannelMember user = channelMemberQueryHandler.getChannelMemberById(message.getSenderId().getValue());

        List<ReactionResponse> reactions = message.getReactions().stream()
                .map(it -> reactionDataMapper.toReactionResponse(it, message))
                .toList();

        return messageDataMapper.messageToMessageResponse(message, channelMemberDataMapper.toUserResponse(user),
                reactions);
    }

}
