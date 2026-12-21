package com.strife.system.messaging.service.dataaccess.outbox.adapter;

import java.util.Collection;
import java.util.List;

import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.port.output.repository.outbox.MessageOutboxRepository;
import com.strife.system.outbox.OutboxStatus;
import com.strife.system.outbox.model.OutboxMessage;
import com.strife.system.messaging.service.dataaccess.outbox.mapper.MessagingOutboxDataAccessMapper;
import com.strife.system.messaging.service.dataaccess.outbox.repository.MessagingOutboxJpaRepository;

@Component
public class MessagingOutboxRepositoryImpl implements MessageOutboxRepository {

    private final MessagingOutboxJpaRepository messagingOutboxJpaRepository;
    private final MessagingOutboxDataAccessMapper messagingOutboxDataAccessMapper;

    public MessagingOutboxRepositoryImpl(MessagingOutboxJpaRepository messagingOutboxJpaRepository, MessagingOutboxDataAccessMapper messagingOutboxDataAccessMapper) {
        this.messagingOutboxJpaRepository = messagingOutboxJpaRepository;
        this.messagingOutboxDataAccessMapper = messagingOutboxDataAccessMapper;
    }

    @Override
    public OutboxMessage save(OutboxMessage outboxMessage) {
        return messagingOutboxDataAccessMapper.messagingOutboxEntityToMessage(messagingOutboxJpaRepository.save(messagingOutboxDataAccessMapper.messagingOutboxMessageToEntity(outboxMessage)));
    }

    @Override
    public List<OutboxMessage> findByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus status) {
        return messagingOutboxJpaRepository.findByTypeInAndOutboxStatus(types, status).stream()
                .map(messagingOutboxDataAccessMapper::messagingOutboxEntityToMessage)
                .toList();
    }

    @Override
    public List<OutboxMessage> findByTypeInAndStatusInAndRetryCountLessThan(Collection<String> types,
            Collection<OutboxStatus> statuses, int maxRetries) {
        return messagingOutboxJpaRepository.findByTypeInAndOutboxStatusInAndRetryCountLessThanOrderByCreatedAt(types, statuses, maxRetries)
                .stream()
                .map(messagingOutboxDataAccessMapper::messagingOutboxEntityToMessage)
                .toList();
    }

    @Override
    public void deleteByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus status) {
        messagingOutboxJpaRepository.deleteByTypeInAndOutboxStatus(types, status);
    }
}
