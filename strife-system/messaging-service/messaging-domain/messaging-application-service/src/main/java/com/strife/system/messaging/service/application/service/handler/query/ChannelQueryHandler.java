package com.strife.system.messaging.service.application.service.handler.query;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.messaging.service.application.service.dto.query.channel.DmChannelQuery;
import com.strife.system.messaging.service.application.service.port.output.repository.channel.ChannelRepository;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.exception.ChannelNotFoundException;

@Component
public class ChannelQueryHandler {

    private final ChannelRepository channelRepository;

    public ChannelQueryHandler(ChannelRepository channelRepository) {
        this.channelRepository = channelRepository;
    }

    @Transactional(readOnly = true)
    public List<Channel> getPrivateChannels(UUID currentUser) {
        return channelRepository.getPrivateChannels(currentUser);
    }

    @Transactional(readOnly = true)
    public Channel getDmChannel(DmChannelQuery query) {
        return channelRepository.getDmChannel(query.currentUser(), query.friendId())
                .orElseThrow(() -> new ChannelNotFoundException(
                        "DM channel not found between " + query.currentUser() + " and " + query.friendId()));
    }

    @Transactional(readOnly = true)
    public Channel getChannelById(UUID channelId) {
        return channelRepository.findById(channelId)
                .orElseThrow(() -> new ChannelNotFoundException(
                        "Channel not found with id " + channelId));
    }

}
