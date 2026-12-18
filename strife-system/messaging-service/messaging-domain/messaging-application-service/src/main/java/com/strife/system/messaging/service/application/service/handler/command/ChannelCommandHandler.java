package com.strife.system.messaging.service.application.service.handler.command;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.dto.command.channel.CreateDmCommand;
import com.strife.system.messaging.service.application.service.dto.command.channel.CreateGroupDmCommand;
import com.strife.system.messaging.service.application.service.port.output.repository.RelationshipRepository;
import com.strife.system.messaging.service.application.service.port.output.repository.channel.ChannelMemberRepository;
import com.strife.system.messaging.service.application.service.port.output.repository.channel.ChannelRepository;
import com.strife.system.messaging.service.domain.core.ChannelDomainService;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.event.channel.ChannelCreatedEvent;
import com.strife.system.messaging.service.domain.core.exception.ChannelMemberNotFoundException;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;
import com.strife.system.messaging.service.domain.core.valueobject.Relationship;

@Component
public class ChannelCommandHandler {

    private final ChannelRepository channelRepository;

    private final ChannelMemberRepository channelMemberRespository;

    private final RelationshipRepository relationshipRepository;

    private final ChannelDomainService channelDomainService;

    public ChannelCommandHandler(ChannelRepository channelRepository, ChannelMemberRepository channelMemberRespository,
            RelationshipRepository relationshipRepository, ChannelDomainService channelDomainService) {
        this.channelRepository = channelRepository;
        this.channelMemberRespository = channelMemberRespository;
        this.relationshipRepository = relationshipRepository;
        this.channelDomainService = channelDomainService;
    }

    @Transactional
    public Channel createChannel(CreateDmCommand command) {
        Optional<Channel> existingDm = channelRepository.getDmChannel(command.currentUserId(), command.memberId());
        if (existingDm.isPresent()) {
            return existingDm.get();
        }

        ChannelMember initiator = channelMemberRespository.findById(command.currentUserId())
                .orElseThrow(() -> new ChannelMemberNotFoundException("Channel member not found"));

        ChannelMember friendDm = channelMemberRespository.findById(command.memberId())
                .orElseThrow(() -> new ChannelMemberNotFoundException("Channel member not found"));

        Relationship relationship = relationshipRepository.findBetween(command.currentUserId(), command.memberId());

        ChannelCreatedEvent event = channelDomainService.openDm(initiator, friendDm, relationship);

        return channelRepository.save(event.getChannel());
    }

    @Transactional
    public Channel createGroupChannel(CreateGroupDmCommand command) {

        Optional<Channel> existingGroupDm = channelRepository.getGroupDmChannelByNameAndOwner(
                command.name(), command.currentUserId());

        if (existingGroupDm.isPresent()) {
            return existingGroupDm.get();
        }

        List<Relationship> relationships = relationshipRepository.findFriendsOf(command.currentUserId());

        ChannelMember owner = channelMemberRespository.findById(command.currentUserId())
                .orElseThrow(() -> new ChannelMemberNotFoundException("Channel member not found"));

        List<ChannelMember> members = channelMemberRespository.findAllByIds(command.memberIds());

        ChannelCreatedEvent event = channelDomainService.createGroupDm(
                owner, command.name(), members, relationships);

        return channelRepository.save(event.getChannel());
    }

}
