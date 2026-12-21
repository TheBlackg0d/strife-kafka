package com.strife.system.user.service.dataaccess.outbox.repository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.strife.system.user.service.dataaccess.outbox.entity.UserOutboxEntity;
import com.strife.system.outbox.OutboxStatus;

public interface UserOutboxJpaRepository extends JpaRepository<UserOutboxEntity, UUID> {

    List<UserOutboxEntity> findByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus outboxStatus);

    List<UserOutboxEntity> findByTypeInAndOutboxStatusInAndRetryCountLessThanOrderByCreatedAt(Collection<String> types,
            Collection<OutboxStatus> outboxStatuses, int retryCount);

    void deleteByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus outboxStatus);
}
