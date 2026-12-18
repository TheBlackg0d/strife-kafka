package com.strife.system.messaging.service.domain.core;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.strife.system.domain.constant.DomainConstants;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.event.channel.ChannelCreatedEvent;
import com.strife.system.messaging.service.domain.core.exception.ChannelDomainException;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;
import com.strife.system.messaging.service.domain.core.valueobject.Relationship;

public class ChannelDomainServiceImpl implements ChannelDomainService {

    @Override
    public ChannelCreatedEvent openDm(ChannelMember initiator, ChannelMember target, Relationship relationship) {
        if (!relationship.isBetween(initiator.getUserId(), target.getUserId())) {
            throw new ChannelDomainException("Cannot open DM: relationship does not match the DM members");
        }

        if (relationship.isBlocked()) {
            throw new ChannelDomainException("Cannot open DM: user is blocked");
        }

        if (!target.acceptsDmFrom(initiator.getUserId(), relationship)) {
            throw new ChannelDomainException("Cannot open DM: target does not accept DMs from initiator");
        }

        Channel channel = Channel.dm(initiator, target);
        channel.initializeChannel();

        return new ChannelCreatedEvent(channel,
                ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));

    }

    @Override
    public ChannelCreatedEvent createGroupDm(ChannelMember owner, String name, List<ChannelMember> members,
            Collection<Relationship> ownerRelationships) {
        Set<UserId> ownerFriends = ownerRelationships.stream()
                .filter(it -> it.involves(owner.getUserId()) && it.isFriend())
                .map(it -> it.getUserId().equals(owner.getUserId()) ? it.getOtherUserId() : it.getUserId())
                .collect(Collectors.toSet());

        if (members.stream()
                .anyMatch(it -> !ownerFriends.contains(it.getUserId()) && !it.getUserId().equals(owner.getUserId()))) {
            throw new ChannelDomainException("Cannot create group DM: a member is not a friend of the owner");
        }

        Channel channel = Channel.groupDm(owner, name, members.stream().collect(Collectors.toSet()));

        channel.isValidGroupDm();
        channel.initializeChannel();

        return new ChannelCreatedEvent(channel,
                ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

}
