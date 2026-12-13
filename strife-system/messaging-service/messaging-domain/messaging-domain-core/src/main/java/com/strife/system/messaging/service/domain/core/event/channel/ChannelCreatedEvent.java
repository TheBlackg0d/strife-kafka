package com.strife.system.messaging.service.domain.core.event.channel;

import java.time.ZonedDateTime;

import com.strife.system.messaging.service.domain.core.entity.Channel;

public class ChannelCreatedEvent extends ChannelEvent {

    public ChannelCreatedEvent(Channel channel, ZonedDateTime occurredAt) {
        super(channel, occurredAt);
    }

}
