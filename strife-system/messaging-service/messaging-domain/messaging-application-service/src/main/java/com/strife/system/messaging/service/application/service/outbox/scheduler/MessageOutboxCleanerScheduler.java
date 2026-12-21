package com.strife.system.messaging.service.application.service.outbox.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.helper.MessageOutboxHelper;
import com.strife.system.outbox.scheduler.AbstractOutboxCleanerScheduler;

@Component
public class MessageOutboxCleanerScheduler extends AbstractOutboxCleanerScheduler {

    public MessageOutboxCleanerScheduler(MessageOutboxHelper messageOutboxHelper) {
        super(messageOutboxHelper, MessageOutboxHelper.MESSAGE_EVENT_TYPES);
    }

    @Override
    @Scheduled(cron = "@hourly")
    public void processOutboxMessage() {
        super.processOutboxMessage();
    }
}
