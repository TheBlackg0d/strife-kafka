package com.strife.system.messaging.service.application.service.port.output.repository.message;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import com.strife.system.messaging.service.domain.core.entity.Message;

public interface MessageRepository {

    Optional<Message> findById(UUID messageId);

    List<Message> findAllByChannelId(UUID channelId);

    Message save(Message message);

    void delete(Message message);

}
