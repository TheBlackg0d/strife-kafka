package com.strife.system.messaging.service.application.service.port.input.service;

import com.strife.system.messaging.service.application.service.dto.response.channel.ChannelResponse;
import com.strife.system.security.jwt.JwtPrincipal;
import java.util.List;
import java.util.UUID;

public interface ChannelApplicationService {

    List<ChannelResponse> getPrivateChannel(JwtPrincipal jwtPrincipal);

    ChannelResponse getDmChannel(JwtPrincipal jwtPrincipal, UUID friendId);

}
