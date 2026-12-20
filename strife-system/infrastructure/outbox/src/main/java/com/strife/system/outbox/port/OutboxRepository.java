package com.strife.system.outbox.port;

import java.util.List;

import com.strife.system.outbox.OutboxStatus;
import com.strife.system.outbox.model.OutboxMessage;

/**
 * Persistence port for a service's outbox table. Each service implements it in its
 * data-access layer on top of its own outbox entity.
 */
public interface OutboxRepository {

    OutboxMessage save(OutboxMessage outboxMessage);

    List<OutboxMessage> findByTypeAndOutboxStatus(String type, OutboxStatus status);

    /** Must return messages ordered by createdAt, oldest first. */
    List<OutboxMessage> findByTypeAndStatusInAndRetryCountLessThan(String type, List<OutboxStatus> statuses,
            int maxRetries);

    void deleteByTypeAndOutboxStatus(String type, OutboxStatus status);
}
