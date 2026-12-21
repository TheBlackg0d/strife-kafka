package com.strife.system.user.service.application.service.outbox.scheduler;

import java.util.Set;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.strife.system.outbox.scheduler.AbstractOutboxCleanerScheduler;
import com.strife.system.user.service.application.service.helper.UserOutboxHelper;

@Component
public class UserOutboxCleanerScheduler extends AbstractOutboxCleanerScheduler {

    public UserOutboxCleanerScheduler(UserOutboxHelper userOutboxHelper) {
        super(userOutboxHelper, Set.of(UserOutboxHelper.RELATIONSHIP_CHANGED_EVENT_TYPE));
    }

    @Override
    @Scheduled(cron = "@hourly")
    public void processOutboxMessage() {
        super.processOutboxMessage();
    }
}
