package com.strife.system.auth.service.application.domain.service.ports.outputs.repository;

import com.strife.system.auth.service.application.domain.service.outbox.model.AccountOutboxMessage;
import com.strife.system.outbox.OutboxStatus;

import java.util.List;

public interface AccountOutboxRepository {

    AccountOutboxMessage save(AccountOutboxMessage accountOutboxMessage);

    List<AccountOutboxMessage> findByTypeAndOutBoxStatus(String type, OutboxStatus status);

    /** Messages of the given type in one of the given statuses that have been retried fewer than maxRetries times. */
    List<AccountOutboxMessage> findByTypeAndStatusInAndRetryCountLessThan(String type, List<OutboxStatus> statuses,
            int maxRetries);

    void deleteByTypeAndOutboxStatus(String type, OutboxStatus status);

}
