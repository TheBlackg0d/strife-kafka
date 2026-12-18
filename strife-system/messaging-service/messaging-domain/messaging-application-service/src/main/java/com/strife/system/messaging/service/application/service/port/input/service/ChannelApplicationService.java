package com.strife.system.messaging.service.application.service.port.input.service;

import com.strife.system.messaging.service.application.service.dto.command.channel.CreateDmCommand;
import com.strife.system.messaging.service.application.service.dto.command.channel.CreateGroupDmCommand;
import com.strife.system.messaging.service.application.service.dto.response.channel.ChannelResponse;
import com.strife.system.messaging.service.application.service.dto.response.channel.ChannelDetailsResponse;
import com.strife.system.security.jwt.JwtPrincipal;
import java.util.List;
import java.util.UUID;

public interface ChannelApplicationService {

    List<ChannelResponse> getPrivateChannels(JwtPrincipal jwtPrincipal);

    ChannelResponse getDmChannel(JwtPrincipal jwtPrincipal, UUID friendId);

    ChannelDetailsResponse getChannelDetails(UUID channelId, JwtPrincipal jwtPrincipal);

    ChannelResponse createDm(CreateDmCommand command);

    ChannelResponse createGroupDm(CreateGroupDmCommand command);

}
