package com.strife.system.auth.service.application.domain.service.outbox.scheduler;

import java.util.Set;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.strife.system.outbox.scheduler.AbstractOutboxCleanerScheduler;

@Component
public class AccountOutboxCleanerScheduler extends AbstractOutboxCleanerScheduler {

    public AccountOutboxCleanerScheduler(AccountOutboxHelper accountOutboxHelper) {
        super(accountOutboxHelper, Set.of(AccountOutboxHelper.ACCOUNT_CREATED));
    }

    @Override
    @Scheduled(cron = "@hourly")
    public void processOutboxMessage() {
        super.processOutboxMessage();
    }
}
