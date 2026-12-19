package com.strife.system.user.service.application.service.ports.outputs.repository;

import java.util.List;
import com.strife.system.user.service.application.service.outbox.model.UserOutboxMessage;

import com.strife.system.outbox.OutboxStatus;

public interface UserOutboxRepository {

    UserOutboxMessage save(UserOutboxMessage userOutboxMessage);

    List<UserOutboxMessage> findByTypeAndOutBoxStatus(String type, OutboxStatus status);

    List<UserOutboxMessage> findByTypeAndStatusInAndRetryCountLessThan(String type, List<OutboxStatus> statuses,
            int maxRetries);

    void deleteByTypeAndOutboxStatus(String type, OutboxStatus status);
}
