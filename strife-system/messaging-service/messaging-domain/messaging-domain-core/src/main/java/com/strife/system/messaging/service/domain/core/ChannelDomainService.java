package com.strife.system.messaging.service.domain.core;

import com.strife.system.messaging.service.domain.core.event.channel.ChannelCreatedEvent;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;
import com.strife.system.messaging.service.domain.core.valueobject.Relationship;

import java.util.Collection;
import java.util.List;

public interface ChannelDomainService {

    ChannelCreatedEvent openDm(ChannelMember initiator, ChannelMember target, Relationship relationship);

    ChannelCreatedEvent createGroupDm(ChannelMember owner, String name, List<ChannelMember> members,
            Collection<Relationship> ownerRelationships);
}
