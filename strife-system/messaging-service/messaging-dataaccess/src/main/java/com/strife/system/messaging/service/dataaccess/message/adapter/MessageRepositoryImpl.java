package com.strife.system.messaging.service.dataaccess.message.adapter;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.strife.system.messaging.service.dataaccess.message.entity.MessageEntity;
import com.strife.system.messaging.service.dataaccess.message.mapper.MessageDataAccessMapper;

import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.port.output.repository.message.MessageRepository;
import com.strife.system.messaging.service.dataaccess.message.repository.MessageJpaRepository;
import com.strife.system.messaging.service.dataaccess.reaction.repository.ReactionJpaRepository;
import com.strife.system.messaging.service.domain.core.entity.Message;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class MessageRepositoryImpl implements MessageRepository {

    private final MessageJpaRepository messageJpaRepository;

    private final MessageDataAccessMapper messageDataAccessMapper;

    @Override
    public Optional<Message> findById(UUID messageId) {
        return messageJpaRepository.findById(messageId)
                .map(messageDataAccessMapper::toMessageDomain);
    }

    @Override
    public List<Message> findAllByChannelId(UUID channelId) {
        return messageJpaRepository.findAllByChannelId(channelId)
                .stream()
                .map(messageDataAccessMapper::toMessageDomain)
                .toList();
    }

    @Override
    public Message save(Message message) {
        MessageEntity messageEntity = messageDataAccessMapper.toMessageEntity(message);
        MessageEntity savedEntity = messageJpaRepository.save(messageEntity);
        return messageDataAccessMapper.toMessageDomain(savedEntity);
    }

    @Override
    public void delete(Message message) {
        messageJpaRepository.deleteById(message.getId().getValue());
    }

}
