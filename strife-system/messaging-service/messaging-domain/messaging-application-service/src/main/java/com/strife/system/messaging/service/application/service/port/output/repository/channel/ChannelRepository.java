package com.strife.system.messaging.service.application.service.port.output.repository.channel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.strife.system.messaging.service.domain.core.entity.Channel;

public interface ChannelRepository {

    List<Channel> getPrivateChannels(UUID currentUser);

    Optional<Channel> getDmChannel(UUID currentUser, UUID friendId);

    Optional<Channel> getGroupDmChannelByNameAndOwner(String name, UUID ownerId);

    Optional<Channel> findById(UUID id);

    Channel save(Channel channel);

}
