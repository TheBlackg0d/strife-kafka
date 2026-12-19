package com.strife.system.user.service.dataaccess.outbox.adapter;

import java.util.List;

import org.springframework.stereotype.Component;

import com.strife.system.outbox.OutboxStatus;
import com.strife.system.user.service.application.service.outbox.model.UserOutboxMessage;
import com.strife.system.user.service.application.service.ports.outputs.repository.UserOutboxRepository;
import com.strife.system.user.service.dataaccess.outbox.mapper.UserOutboxDataAccessMapper;
import com.strife.system.user.service.dataaccess.outbox.repository.UserOutboxJpaRepository;

@Component
public class UserOutboxRepositoryImpl implements UserOutboxRepository {

    private final UserOutboxJpaRepository userOutboxJpaRepository;
    private final UserOutboxDataAccessMapper userOutboxDataAccessMapper;

    public UserOutboxRepositoryImpl(UserOutboxJpaRepository userOutboxJpaRepository,
            UserOutboxDataAccessMapper userOutboxDataAccessMapper) {
        this.userOutboxJpaRepository = userOutboxJpaRepository;
        this.userOutboxDataAccessMapper = userOutboxDataAccessMapper;
    }

    @Override
    public UserOutboxMessage save(UserOutboxMessage userOutboxMessage) {
        return userOutboxDataAccessMapper.userOutboxEntityToMessage(
                userOutboxJpaRepository.save(
                        userOutboxDataAccessMapper.userOutboxMessageToEntity(userOutboxMessage)));
    }

    @Override
    public List<UserOutboxMessage> findByTypeAndOutBoxStatus(String type, OutboxStatus status) {
        return userOutboxJpaRepository.findByTypeAndOutboxStatus(type, status).stream()
                .map(userOutboxDataAccessMapper::userOutboxEntityToMessage)
                .toList();
    }

    @Override
    public List<UserOutboxMessage> findByTypeAndStatusInAndRetryCountLessThan(String type,
            List<OutboxStatus> statuses, int maxRetries) {
        return userOutboxJpaRepository
                .findByTypeAndOutboxStatusInAndRetryCountLessThanOrderByCreatedAt(type, statuses, maxRetries).stream()
                .map(userOutboxDataAccessMapper::userOutboxEntityToMessage)
                .toList();
    }

    @Override
    public void deleteByTypeAndOutboxStatus(String type, OutboxStatus status) {
        userOutboxJpaRepository.deleteByTypeAndOutboxStatus(type, status);
    }
}
