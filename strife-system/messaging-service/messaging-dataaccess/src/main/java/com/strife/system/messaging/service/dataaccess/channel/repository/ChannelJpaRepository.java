package com.strife.system.messaging.service.dataaccess.channel.repository;

import com.strife.system.messaging.service.dataaccess.channel.entity.ChannelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ChannelJpaRepository extends JpaRepository<ChannelEntity, UUID> {

}
