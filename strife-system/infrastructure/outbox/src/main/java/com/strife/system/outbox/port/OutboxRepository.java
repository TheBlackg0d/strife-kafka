package com.strife.system.outbox.port;

import java.util.Collection;
import java.util.List;

import com.strife.system.outbox.OutboxStatus;
import com.strife.system.outbox.model.OutboxMessage;

/**
 * Persistence port for a service's outbox table. Each service implements it in its
 * data-access layer on top of its own outbox entity.
 */
public interface OutboxRepository {

    OutboxMessage save(OutboxMessage outboxMessage);

    List<OutboxMessage> findByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus status);

    /**
     * Messages of any of the given types, in one of the given statuses, retried fewer than
     * maxRetries times. Must be ordered by createdAt, oldest first: the scheduler publishes
     * them in this order.
     */
    List<OutboxMessage> findByTypeInAndStatusInAndRetryCountLessThan(Collection<String> types,
            Collection<OutboxStatus> statuses, int maxRetries);

    void deleteByTypeInAndOutboxStatus(Collection<String> types, OutboxStatus status);
}
