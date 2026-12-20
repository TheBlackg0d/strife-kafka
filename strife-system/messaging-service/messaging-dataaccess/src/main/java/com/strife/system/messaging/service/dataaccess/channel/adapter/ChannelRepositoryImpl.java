package com.strife.system.messaging.service.dataaccess.channel.adapter;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.port.output.repository.channel.ChannelRepository;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelType;
import com.strife.system.messaging.service.dataaccess.channel.entity.ChannelEntity;
import com.strife.system.messaging.service.dataaccess.channel.mapper.ChannelDataAccessMapper;
import com.strife.system.messaging.service.dataaccess.channel.repository.ChannelJpaRepository;
import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class ChannelRepositoryImpl implements ChannelRepository {

    private final ChannelJpaRepository channelJpaRepository;

    private final ChannelDataAccessMapper channelDataAccessMapper;

    @Override
    public List<Channel> getPrivateChannels(UUID currentUser) {

        return channelJpaRepository
                .findByChannelTypesAndMemberId(currentUser, Set.of(ChannelType.GROUP_DM, ChannelType.DM)).stream().map(
                        channelDataAccessMapper::toChannelDomain)
                .toList();
    }

    @Override
    public Optional<Channel> getDmChannel(UUID currentUser, UUID friendId) {
        return channelJpaRepository
                .findByChannelTypesAndMemberId(currentUser, Set.of(ChannelType.DM)).stream()
                .filter(channel -> channel.getMembers().stream()
                        .anyMatch(member -> member.getUserId().equals(friendId)))
                .map(channelDataAccessMapper::toChannelDomain)
                .findFirst();
    }

    @Override
    public Optional<Channel> getGroupDmChannelByNameAndOwner(String name, UUID ownerId) {
        return channelJpaRepository.findGroupDmByNameAndOwnerId(name, ownerId)
                .map(channelDataAccessMapper::toChannelDomain);
    }

    @Override
    public Optional<Channel> findById(UUID id) {
        return channelJpaRepository.findById(id)
                .map(channelDataAccessMapper::toChannelDomain);
    }

    @Override
    public Channel save(Channel channel) {
        ChannelEntity channelEntity = channelDataAccessMapper.toChannelEntity(channel);
        return channelDataAccessMapper.toChannelDomain(channelJpaRepository.save(channelEntity));
    }

}
