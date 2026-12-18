package com.strife.system.messaging.service.application.service.port.output.repository.channel;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;
import com.strife.system.messaging.service.domain.core.valueobject.DmPrivacy;

public interface ChannelMemberRepository {

    Optional<ChannelMember> findById(UUID userId);

    List<ChannelMember> findAllByIds(Collection<UUID> userIds);

    void saveDmPrivacy(UUID userId, DmPrivacy dmPrivacy);

}
