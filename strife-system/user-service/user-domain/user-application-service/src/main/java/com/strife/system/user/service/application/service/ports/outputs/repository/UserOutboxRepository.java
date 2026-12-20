package com.strife.system.user.service.application.service.ports.outputs.repository;

import com.strife.system.outbox.port.OutboxRepository;

/** user-service's outbox port, backed by the user_outbox table. */
public interface UserOutboxRepository extends OutboxRepository {
}
