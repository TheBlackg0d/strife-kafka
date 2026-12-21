package com.strife.system.auth.service.dataaccess.outbox.adapter;

import java.util.Collection;
import java.util.List;

import org.springframework.stereotype.Component;

import com.strife.system.auth.service.application.domain.service.ports.outputs.repository.AccountOutboxRepository;
import com.strife.system.outbox.OutboxStatus;
import com.strife.system.outbox.model.OutboxMessage;
import com.strife.system.auth.service.dataaccess.outbox.mapper.AccountOutboxDataAccessMapper;
import com.strife.system.auth.service.dataaccess.outbox.repository.AccountOutboxJpaRepository;

@Component
public class AccountOutboxRepositoryImpl implements AccountOutboxRepository {

    private final AccountOutboxJpaRepository accountOutboxJpaRepository;
    private final AccountOutboxDataAccessMapper accountOutboxDataAccessMapper;

    public AccountOutboxRepositoryImpl(AccountOutboxJpaRepository accountOutboxJpaRepository, AccountOutboxDataAccessMapper accountOutboxDataAccessMapper) {
        this.accountOutboxJpaRepository = accountOutboxJpaRepository;
        this.accountOutboxDataAccessMapper = accountOutboxDataAccessMapper;
    }

    @Override
    public OutboxMessage save(OutboxMessage outboxMessage) {
        return accountOutboxDataAccessMapper.accountOutboxEntityToMessage(accountOutboxJpaRepository.save(accountOutboxDataAccessMapper.accountOutboxMessageToEntity(outboxMessage)));
    }

    @Override
    public List<OutboxMessage> findByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus status) {
        return accountOutboxJpaRepository.findByTypeInAndOutboxStatus(types, status).stream()
                .map(accountOutboxDataAccessMapper::accountOutboxEntityToMessage)
                .toList();
    }

    @Override
    public List<OutboxMessage> findByTypeInAndStatusInAndRetryCountLessThan(Collection<String> types,
            Collection<OutboxStatus> statuses, int maxRetries) {
        return accountOutboxJpaRepository.findByTypeInAndOutboxStatusInAndRetryCountLessThanOrderByCreatedAt(types, statuses, maxRetries)
                .stream()
                .map(accountOutboxDataAccessMapper::accountOutboxEntityToMessage)
                .toList();
    }

    @Override
    public void deleteByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus status) {
        accountOutboxJpaRepository.deleteByTypeInAndOutboxStatus(types, status);
    }
}
