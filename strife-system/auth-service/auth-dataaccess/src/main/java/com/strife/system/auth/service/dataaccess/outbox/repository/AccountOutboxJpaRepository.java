package com.strife.system.auth.service.dataaccess.outbox.repository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.strife.system.auth.service.dataaccess.outbox.entity.AccountOutboxEntity;
import com.strife.system.outbox.OutboxStatus;

public interface AccountOutboxJpaRepository extends JpaRepository<AccountOutboxEntity, UUID> {

    List<AccountOutboxEntity> findByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus outboxStatus);

    List<AccountOutboxEntity> findByTypeInAndOutboxStatusInAndRetryCountLessThanOrderByCreatedAt(Collection<String> types,
            Collection<OutboxStatus> outboxStatuses, int retryCount);

    void deleteByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus outboxStatus);
}
