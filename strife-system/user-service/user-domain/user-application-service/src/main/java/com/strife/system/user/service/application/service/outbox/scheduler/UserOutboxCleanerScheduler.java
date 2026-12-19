package com.strife.system.user.service.application.service.outbox.scheduler;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.strife.system.user.service.application.service.helper.UserOutboxHelper;
import com.strife.system.user.service.application.service.outbox.model.UserOutboxMessage;
import com.strife.system.outbox.OutboxScheduler;
import com.strife.system.outbox.OutboxStatus;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@AllArgsConstructor
public class UserOutboxCleanerScheduler implements OutboxScheduler {

    private final UserOutboxHelper userOutboxHelper;

    @Override
    @Scheduled(cron = "@hourly")
    public void processOutboxMessage() {
        List<UserOutboxMessage> messages = userOutboxHelper.findByTypeAndOutboxStatus(
                UserOutboxHelper.RELATIONSHIP_CHANGED_EVENT_TYPE, OutboxStatus.COMPLETED);

        if (messages == null || messages.isEmpty()) {
            return;
        }

        log.info("Found {} completed outbox messages to clean up. the payloads are: {}", messages.size(),
                messages.stream().map(UserOutboxMessage::payload).collect(Collectors.joining("\n")));
        userOutboxHelper.deleteOutboxMessageByTypeAndOutboxStatus(
                UserOutboxHelper.RELATIONSHIP_CHANGED_EVENT_TYPE, OutboxStatus.COMPLETED);

        log.info("Deleted completed outbox messages for type {} plus the number of messages deleted: {}",
                UserOutboxHelper.RELATIONSHIP_CHANGED_EVENT_TYPE, messages.size());
    }
}
