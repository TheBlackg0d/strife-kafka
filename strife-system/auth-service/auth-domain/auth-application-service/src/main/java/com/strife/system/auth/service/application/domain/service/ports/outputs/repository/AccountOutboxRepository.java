package com.strife.system.auth.service.application.domain.service.ports.outputs.repository;

import com.strife.system.outbox.port.OutboxRepository;

/** auth-service's outbox port, backed by the account_outbox table. */
public interface AccountOutboxRepository extends OutboxRepository {
}
