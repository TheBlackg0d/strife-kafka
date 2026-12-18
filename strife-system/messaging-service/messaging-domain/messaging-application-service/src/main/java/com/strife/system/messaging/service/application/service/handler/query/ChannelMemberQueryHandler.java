package com.strife.system.messaging.service.application.service.handler.query;

import java.util.UUID;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.application.service.port.output.repository.RelationshipRepository;
import com.strife.system.messaging.service.application.service.port.output.repository.channel.ChannelMemberRepository;
import com.strife.system.messaging.service.domain.core.exception.ChannelMemberNotFoundException;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class ChannelMemberQueryHandler {

    private final ChannelMemberRepository channelMemberRepository;

    private final RelationshipRepository relationshipRepository;

    @Transactional(readOnly = true)
    public ChannelMember getChannelMemberById(UUID channelMemberId) {
        return channelMemberRepository.findById(channelMemberId)
                .orElseThrow(() -> new ChannelMemberNotFoundException("Channel member not found"));
    }

    @Transactional(readOnly = true)
    public List<ChannelMember> getChannelFriends(UserId userId) {
        return relationshipRepository.findFriendsOf(userId.getValue()).stream()
                .map(friend -> channelMemberRepository.findById(friend.getFriendId(userId).getValue())
                        .orElseThrow(() -> new ChannelMemberNotFoundException("Channel member not found")))
                .toList();
    }
}