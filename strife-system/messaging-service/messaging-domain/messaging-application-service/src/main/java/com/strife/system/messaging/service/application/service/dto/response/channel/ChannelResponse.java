package com.strife.system.messaging.service.application.service.dto.response.channel;

import java.util.UUID;

import com.strife.system.messaging.service.domain.core.valueobject.ChannelType;

import lombok.Builder;

@Builder
public record ChannelResponse(UUID id, String channelTitle, UUID ownerId, UUID guildId, ChannelType type,
                int memberCount) {

}
