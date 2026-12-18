package com.strife.system.messaging.service.application.service.impl.channel;

import com.strife.system.messaging.service.application.service.handler.query.ChannelMemberQueryHandler;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.application.service.dto.command.channel.CreateDmCommand;
import com.strife.system.messaging.service.application.service.dto.command.channel.CreateGroupDmCommand;
import com.strife.system.messaging.service.application.service.dto.query.channel.DmChannelQuery;
import com.strife.system.messaging.service.application.service.dto.response.channel.ChannelDetailsResponse;
import com.strife.system.messaging.service.application.service.dto.response.channel.ChannelResponse;
import com.strife.system.messaging.service.application.service.dto.response.message.MessageResponse;
import com.strife.system.messaging.service.application.service.handler.command.ChannelCommandHandler;
import com.strife.system.messaging.service.application.service.handler.query.ChannelQueryHandler;
import com.strife.system.messaging.service.application.service.handler.query.MessageQueryHandler;
import com.strife.system.messaging.service.application.service.mapper.ChannelDataMapper;
import com.strife.system.messaging.service.application.service.mapper.ChannelMemberDataMapper;
import com.strife.system.messaging.service.application.service.mapper.MessageDataMapper;
import com.strife.system.messaging.service.application.service.dto.response.user.UserResponse;
import com.strife.system.messaging.service.application.service.helper.MessageHelper;
import com.strife.system.messaging.service.application.service.port.input.service.ChannelApplicationService;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelType;
import com.strife.system.security.jwt.JwtPrincipal;

import lombok.AllArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ChannelApplicationServiceImpl implements ChannelApplicationService {

    private final ChannelCommandHandler channelCommandHandler;

    private final MessageQueryHandler messageQueryHandler;

    private final ChannelQueryHandler channelQueryHandler;

    private final ChannelMemberQueryHandler channelMemberQueryHandler;

    private final ChannelDataMapper channelDataMapper;

    private final MessageDataMapper messageDataMapper;

    private final MessageHelper messageHelper;

    private final ChannelMemberDataMapper channelMemberDataMapper;

    @Override
    public List<ChannelResponse> getPrivateChannels(JwtPrincipal jwtPrincipal) {
        return channelQueryHandler.getPrivateChannels(jwtPrincipal.id())
                .stream()
                .map(channelDataMapper::channelToChannelResponse)
                .toList();
    }

    @Override
    public ChannelResponse getDmChannel(JwtPrincipal jwtPrincipal, UUID friendId) {
        DmChannelQuery dmChannelQuery = new DmChannelQuery(jwtPrincipal.id(), friendId);
        return channelDataMapper.channelToChannelResponse(
                channelQueryHandler.getDmChannel(dmChannelQuery));
    }

    @Override
    public ChannelDetailsResponse getChannelDetails(UUID channelId, JwtPrincipal jwtPrincipal) {

        List<MessageResponse> messages = messageQueryHandler.getMessagesByChannelId(channelId)
                .stream().map(messageHelper::buildMessageResponse).toList();

        Channel channel = channelQueryHandler.getChannelById(channelId);
        UserResponse currentUser = channelMemberDataMapper.toUserResponse(
                channelMemberQueryHandler.getChannelMemberById(jwtPrincipal.id()));

        List<ChannelMember> friends = channelMemberQueryHandler.getChannelFriends(new UserId(jwtPrincipal.id()));

        return ChannelDetailsResponse.builder()
                .channel(channelDataMapper.channelToChannelResponse(channel))
                .messages(messages)
                .currentUser(currentUser)
                .isGroupChannel(!channel.getChannelType().equals(ChannelType.DM))
                .friends(friends.stream().map(channelMemberDataMapper::toUserResponse).toList())
                .participants(channel.getMembers().stream().map(channelMemberDataMapper::toUserResponse).toList())
                .build();
    }

    @Override
    public ChannelResponse createDm(CreateDmCommand command) {
        return channelDataMapper.channelToChannelResponse(
                channelCommandHandler.createChannel(command));
    }

    @Override
    public ChannelResponse createGroupDm(CreateGroupDmCommand command) {
        return channelDataMapper.channelToChannelResponse(
                channelCommandHandler.createGroupChannel(command));
    }

}
