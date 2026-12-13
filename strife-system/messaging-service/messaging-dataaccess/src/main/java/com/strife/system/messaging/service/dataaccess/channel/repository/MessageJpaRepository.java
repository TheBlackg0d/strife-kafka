package com.strife.system.messaging.service.dataaccess.channel.repository;

import com.strife.system.messaging.service.dataaccess.channel.entity.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MessageJpaRepository extends JpaRepository<MessageEntity, UUID> {

}
