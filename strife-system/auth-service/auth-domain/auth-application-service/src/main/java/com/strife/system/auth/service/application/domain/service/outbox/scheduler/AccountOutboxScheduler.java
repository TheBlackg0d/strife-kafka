package com.strife.system.auth.service.application.domain.service.outbox.scheduler;

import java.time.Duration;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.strife.system.auth.service.application.domain.service.config.AuthServiceConfigData;
import com.strife.system.auth.service.application.domain.service.ports.outputs.message.publisher.AccountCreatedMessagePublisher;
import com.strife.system.outbox.scheduler.AbstractOutboxScheduler;

@Component
public class AccountOutboxScheduler extends AbstractOutboxScheduler {

    public AccountOutboxScheduler(AccountOutboxHelper accountOutboxHelper,
            AccountCreatedMessagePublisher accountCreatedMessagePublisher,
            AuthServiceConfigData authServiceConfigData) {
        super(accountOutboxHelper, accountCreatedMessagePublisher, AccountOutboxHelper.ACCOUNT_CREATED,
                authServiceConfigData.outboxMaxRetries(),
                Duration.ofMillis(authServiceConfigData.outboxRetryBaseDelayMs()));
    }

    @Override
    @Scheduled(fixedDelayString = "${auth-service.outbox-scheduler-fixed-delay}", initialDelayString = "${auth-service.outbox-scheduler-initial-delay}")
    public void processOutboxMessage() {
        super.processOutboxMessage();
    }
}
