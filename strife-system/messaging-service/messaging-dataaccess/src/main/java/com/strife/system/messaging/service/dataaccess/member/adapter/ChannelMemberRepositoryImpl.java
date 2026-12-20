package com.strife.system.messaging.service.dataaccess.member.adapter;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.port.output.repository.channel.ChannelMemberRepository;
import com.strife.system.messaging.service.dataaccess.member.mapper.ChannelMemberDataAccessMapper;
import com.strife.system.messaging.service.dataaccess.member.repository.MemberSettingsJpaRepository;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;
import com.strife.system.messaging.service.domain.core.valueobject.DmPrivacy;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class ChannelMemberRepositoryImpl implements ChannelMemberRepository {

    private final ChannelMemberDataAccessMapper channelMemberDataAccessMapper;

    private final MemberSettingsJpaRepository memberSettingsJpaRepository;

    @Override
    public Optional<ChannelMember> findById(UUID userId) {
        return memberSettingsJpaRepository.findById(userId)
                .map(channelMemberDataAccessMapper::toChannelMemberDomain);
    }

    @Override
    public List<ChannelMember> findAllByIds(Collection<UUID> userIds) {
        return memberSettingsJpaRepository.findAllById(userIds).stream()
                .map(channelMemberDataAccessMapper::toChannelMemberDomain)
                .toList();
    }

    @Override
    public void saveDmPrivacy(UUID userId, DmPrivacy dmPrivacy) {
        memberSettingsJpaRepository.findById(userId).ifPresent(entity -> {
            entity.setDmPrivacy(dmPrivacy);
            memberSettingsJpaRepository.save(entity);
        });
    }

}
