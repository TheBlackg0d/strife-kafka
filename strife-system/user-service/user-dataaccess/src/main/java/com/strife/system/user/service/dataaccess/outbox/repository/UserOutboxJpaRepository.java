package com.strife.system.user.service.dataaccess.outbox.repository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.strife.system.outbox.OutboxStatus;
import com.strife.system.user.service.dataaccess.outbox.entity.UserOutboxEntity;

public interface UserOutboxJpaRepository extends JpaRepository<UserOutboxEntity, UUID> {

    List<UserOutboxEntity> findByTypeAndOutboxStatus(String type, OutboxStatus outboxStatus);

    List<UserOutboxEntity> findByTypeAndOutboxStatusInAndRetryCountLessThanOrderByCreatedAt(String type,
            Collection<OutboxStatus> outboxStatuses, int retryCount);

    void deleteByTypeAndOutboxStatus(String type, OutboxStatus outboxStatus);
}
