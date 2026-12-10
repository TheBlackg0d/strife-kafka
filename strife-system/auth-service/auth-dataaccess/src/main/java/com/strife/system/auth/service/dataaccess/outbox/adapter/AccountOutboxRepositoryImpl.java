package com.strife.system.auth.service.dataaccess.outbox.adapter;

import java.util.List;

import org.springframework.stereotype.Component;

import com.strife.system.auth.service.application.domain.service.outbox.model.AccountOutboxMessage;
import com.strife.system.auth.service.application.domain.service.ports.outputs.repository.AccountOutboxRepository;
import com.strife.system.auth.service.dataaccess.outbox.mapper.AccountOutboxDataAccessMapper;
import com.strife.system.auth.service.dataaccess.outbox.repository.AccountOutboxJpaRepository;
import com.strife.system.outbox.OutboxStatus;

@Component
public class AccountOutboxRepositoryImpl implements AccountOutboxRepository {

    private final AccountOutboxJpaRepository accountOutboxJpaRepository;
    private final AccountOutboxDataAccessMapper accountOutboxDataAccessMapper;

    public AccountOutboxRepositoryImpl(AccountOutboxJpaRepository accountOutboxJpaRepository,
            AccountOutboxDataAccessMapper accountOutboxDataAccessMapper) {
        this.accountOutboxJpaRepository = accountOutboxJpaRepository;
        this.accountOutboxDataAccessMapper = accountOutboxDataAccessMapper;
    }

    @Override
    public AccountOutboxMessage save(AccountOutboxMessage accountOutboxMessage) {
        return accountOutboxDataAccessMapper.accountOutboxEntityToMessage(
                accountOutboxJpaRepository.save(
                        accountOutboxDataAccessMapper.accountOutboxMessageToEntity(accountOutboxMessage)));
    }

    @Override
    public List<AccountOutboxMessage> findByTypeAndOutBoxStatus(String type, OutboxStatus status) {
        return accountOutboxJpaRepository.findByTypeAndOutboxStatus(type, status).stream()
                .map(accountOutboxDataAccessMapper::accountOutboxEntityToMessage)
                .toList();
    }

    @Override
    public List<AccountOutboxMessage> findByTypeAndStatusInAndRetryCountLessThan(String type,
            List<OutboxStatus> statuses, int maxRetries) {
        return accountOutboxJpaRepository
                .findByTypeAndOutboxStatusInAndRetryCountLessThanOrderByCreatedAt(type, statuses, maxRetries).stream()
                .map(accountOutboxDataAccessMapper::accountOutboxEntityToMessage)
                .toList();
    }

    @Override
    public void deleteByTypeAndOutboxStatus(String type, OutboxStatus status) {
        accountOutboxJpaRepository.deleteByTypeAndOutboxStatus(type, status);
    }
}
