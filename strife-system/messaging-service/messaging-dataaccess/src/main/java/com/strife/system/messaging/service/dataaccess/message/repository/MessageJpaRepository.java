package com.strife.system.messaging.service.dataaccess.message.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.strife.system.messaging.service.dataaccess.message.entity.MessageEntity;

public interface MessageJpaRepository extends JpaRepository<MessageEntity, UUID> {

    List<MessageEntity> findAllByChannelId(UUID channelId);

}
