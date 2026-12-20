package com.strife.system.auth.service.application.domain.service.outbox.scheduler;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.auth.service.application.domain.service.outbox.model.AccountCreatedEventPayload;
import com.strife.system.auth.service.application.domain.service.ports.outputs.repository.AccountOutboxRepository;
import com.strife.system.outbox.helper.OutboxHelper;

import tools.jackson.databind.ObjectMapper;

@Component
public class AccountOutboxHelper extends OutboxHelper {

    public static final String ACCOUNT_CREATED = "AccountCreated";

    public AccountOutboxHelper(AccountOutboxRepository accountOutboxRepository, ObjectMapper objectMapper) {
        super(accountOutboxRepository, objectMapper);
    }

    @Transactional
    public void saveAccountCreatedOutboxMessage(AccountCreatedEventPayload payload) {
        saveOutboxMessage(payload.accountId(), ACCOUNT_CREATED, payload);
    }
}
