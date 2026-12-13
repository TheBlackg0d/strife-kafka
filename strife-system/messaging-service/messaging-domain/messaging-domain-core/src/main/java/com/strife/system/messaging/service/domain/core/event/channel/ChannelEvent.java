package com.strife.system.messaging.service.domain.core.event.channel;

import com.strife.system.domain.event.DomainEvent;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import java.time.ZonedDateTime;

public abstract class ChannelEvent implements DomainEvent<Channel> {

    private final Channel channel;
    private final ZonedDateTime occurredAt;

    public ChannelEvent(Channel channel, ZonedDateTime occurredAt) {
        this.channel = channel;
        this.occurredAt = occurredAt;
    }

    public Channel getChannel() {
        return channel;
    }

    public ZonedDateTime getOccurredAt() {
        return occurredAt;
    }
}
