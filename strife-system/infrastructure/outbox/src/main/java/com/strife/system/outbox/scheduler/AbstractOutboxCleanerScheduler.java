package com.strife.system.outbox.scheduler;

import java.util.List;
import java.util.stream.Collectors;

import com.strife.system.outbox.OutboxScheduler;
import com.strife.system.outbox.OutboxStatus;
import com.strife.system.outbox.helper.OutboxHelper;
import com.strife.system.outbox.model.OutboxMessage;

import lombok.extern.slf4j.Slf4j;

/**
 * Deletes COMPLETED outbox messages of one type. A service extends it as a {@code @Component}
 * and overrides {@link #processOutboxMessage()} with its own {@code @Scheduled} timing,
 * calling {@code super.processOutboxMessage()}.
 */
@Slf4j
public abstract class AbstractOutboxCleanerScheduler implements OutboxScheduler {

    private final OutboxHelper outboxHelper;
    private final String type;

    protected AbstractOutboxCleanerScheduler(OutboxHelper outboxHelper, String type) {
        this.outboxHelper = outboxHelper;
        this.type = type;
    }

    @Override
    public void processOutboxMessage() {
        List<OutboxMessage> messages = outboxHelper.findByTypeAndOutboxStatus(type, OutboxStatus.COMPLETED);

        if (messages == null || messages.isEmpty()) {
            return;
        }

        log.info("Found {} completed {} outbox messages to clean up. The payloads are: {}", messages.size(), type,
                messages.stream().map(OutboxMessage::payload).collect(Collectors.joining("\n")));
        outboxHelper.deleteOutboxMessageByTypeAndOutboxStatus(type, OutboxStatus.COMPLETED);

        log.info("Deleted {} completed outbox messages of type {}", messages.size(), type);
    }
}
