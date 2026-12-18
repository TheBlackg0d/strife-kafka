package com.strife.system.messaging.service.application.service.handler.query;

import org.springframework.stereotype.Component;
import java.util.List;
import java.util.UUID;

import com.strife.system.messaging.service.application.service.port.output.repository.message.MessageRepository;
import com.strife.system.messaging.service.domain.core.entity.Message;

@Component
public class MessageQueryHandler {

    private MessageRepository messageRepository;

    public MessageQueryHandler(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public List<Message> getMessagesByChannelId(UUID channelId) {
        return messageRepository.findAllByChannelId(channelId);
    }

}
