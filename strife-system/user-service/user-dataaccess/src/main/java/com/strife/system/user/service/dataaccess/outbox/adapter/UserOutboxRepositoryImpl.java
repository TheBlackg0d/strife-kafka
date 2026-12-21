package com.strife.system.user.service.dataaccess.outbox.adapter;

import java.util.Collection;
import java.util.List;

import org.springframework.stereotype.Component;

import com.strife.system.user.service.application.service.ports.outputs.repository.UserOutboxRepository;
import com.strife.system.outbox.OutboxStatus;
import com.strife.system.outbox.model.OutboxMessage;
import com.strife.system.user.service.dataaccess.outbox.mapper.UserOutboxDataAccessMapper;
import com.strife.system.user.service.dataaccess.outbox.repository.UserOutboxJpaRepository;

@Component
public class UserOutboxRepositoryImpl implements UserOutboxRepository {

    private final UserOutboxJpaRepository userOutboxJpaRepository;
    private final UserOutboxDataAccessMapper userOutboxDataAccessMapper;

    public UserOutboxRepositoryImpl(UserOutboxJpaRepository userOutboxJpaRepository, UserOutboxDataAccessMapper userOutboxDataAccessMapper) {
        this.userOutboxJpaRepository = userOutboxJpaRepository;
        this.userOutboxDataAccessMapper = userOutboxDataAccessMapper;
    }

    @Override
    public OutboxMessage save(OutboxMessage outboxMessage) {
        return userOutboxDataAccessMapper.userOutboxEntityToMessage(userOutboxJpaRepository.save(userOutboxDataAccessMapper.userOutboxMessageToEntity(outboxMessage)));
    }

    @Override
    public List<OutboxMessage> findByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus status) {
        return userOutboxJpaRepository.findByTypeInAndOutboxStatus(types, status).stream()
                .map(userOutboxDataAccessMapper::userOutboxEntityToMessage)
                .toList();
    }

    @Override
    public List<OutboxMessage> findByTypeInAndStatusInAndRetryCountLessThan(Collection<String> types,
            Collection<OutboxStatus> statuses, int maxRetries) {
        return userOutboxJpaRepository.findByTypeInAndOutboxStatusInAndRetryCountLessThanOrderByCreatedAt(types, statuses, maxRetries)
                .stream()
                .map(userOutboxDataAccessMapper::userOutboxEntityToMessage)
                .toList();
    }

    @Override
    public void deleteByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus status) {
        userOutboxJpaRepository.deleteByTypeInAndOutboxStatus(types, status);
    }
}
