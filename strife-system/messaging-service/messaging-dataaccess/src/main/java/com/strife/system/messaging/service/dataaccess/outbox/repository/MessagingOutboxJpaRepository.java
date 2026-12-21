package com.strife.system.messaging.service.dataaccess.outbox.repository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.strife.system.messaging.service.dataaccess.outbox.entity.MessagingOutboxEntity;
import com.strife.system.outbox.OutboxStatus;

public interface MessagingOutboxJpaRepository extends JpaRepository<MessagingOutboxEntity, UUID> {

    List<MessagingOutboxEntity> findByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus outboxStatus);

    List<MessagingOutboxEntity> findByTypeInAndOutboxStatusInAndRetryCountLessThanOrderByCreatedAt(Collection<String> types,
            Collection<OutboxStatus> outboxStatuses, int retryCount);

    void deleteByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus outboxStatus);
}
