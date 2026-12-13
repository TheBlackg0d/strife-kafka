package com.strife.system.messaging.service.domain.core;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.domain.core.event.channel.ChannelCreatedEvent;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;

import java.util.List;
import java.util.Set;

public interface ChannelDomainService {

    ChannelCreatedEvent openDm(ChannelMember initiator, ChannelMember target, boolean areFriend, boolean blocked);

    ChannelCreatedEvent createGroupDm(ChannelMember owner, String name, List<ChannelMember> members,
            Set<UserId> ownerFriends);
}
