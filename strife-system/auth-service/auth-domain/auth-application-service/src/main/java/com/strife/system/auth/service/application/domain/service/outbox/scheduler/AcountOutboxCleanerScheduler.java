package com.strife.system.auth.service.application.domain.service.outbox.scheduler;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.strife.system.auth.service.application.domain.service.outbox.model.AccountOutboxMessage;
import com.strife.system.outbox.OutboxScheduler;
import com.strife.system.outbox.OutboxStatus;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class AcountOutboxCleanerScheduler implements OutboxScheduler {

    private final AccountOutboxHelper accountOutboxHelper;

    public AcountOutboxCleanerScheduler(AccountOutboxHelper accountOutboxHelper) {
        this.accountOutboxHelper = accountOutboxHelper;
    }

    @Override
    @Scheduled(cron = "@hourly")
    public void processOutboxMessage() {
        List<AccountOutboxMessage> messages = accountOutboxHelper
                .findByTypeAndOutBoxStatus(AccountOutboxHelper.ACCOUNT_CREATED, OutboxStatus.COMPLETED);

        if (messages != null && !messages.isEmpty()) {
            log.info("Receive {} Account Outbox Message for cleanup the payloads: {}", messages.size(),
                    messages.stream().map(it -> it.payload()).collect(Collectors.joining("\n")));

            accountOutboxHelper.deleteByTypeAndOutboxStatus(AccountOutboxHelper.ACCOUNT_CREATED,
                    OutboxStatus.COMPLETED);

            log.info("Deleted {} Account Outbox Message for cleanup", messages.size());
        }
    }

}
