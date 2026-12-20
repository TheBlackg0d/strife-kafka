package com.strife.system.messaging.service.dataaccess.outbox.repository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.strife.system.messaging.service.dataaccess.outbox.entity.MessagingOutboxEntity;
import com.strife.system.outbox.OutboxStatus;

public interface MessagingOutboxJpaRepository extends JpaRepository<MessagingOutboxEntity, UUID> {

    List<MessagingOutboxEntity> findByTypeAndOutboxStatus(String type, OutboxStatus outboxStatus);

    List<MessagingOutboxEntity> findByTypeAndOutboxStatusInAndRetryCountLessThanOrderByCreatedAt(String type,
            Collection<OutboxStatus> outboxStatuses, int retryCount);

    void deleteByTypeAndOutboxStatus(String type, OutboxStatus outboxStatus);
}
