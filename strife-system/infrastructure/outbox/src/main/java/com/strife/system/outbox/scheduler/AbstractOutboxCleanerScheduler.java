package com.strife.system.outbox.scheduler;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.strife.system.outbox.OutboxScheduler;
import com.strife.system.outbox.OutboxStatus;
import com.strife.system.outbox.helper.OutboxHelper;
import com.strife.system.outbox.model.OutboxMessage;

import lombok.extern.slf4j.Slf4j;

/**
 * Deletes COMPLETED outbox messages of the given types. A service extends it as a
 * {@code @Component} and overrides {@link #processOutboxMessage()} with its own
 * {@code @Scheduled} timing, calling {@code super.processOutboxMessage()}.
 */
@Slf4j
public abstract class AbstractOutboxCleanerScheduler implements OutboxScheduler {

    private final OutboxHelper outboxHelper;
    private final Set<String> types;

    protected AbstractOutboxCleanerScheduler(OutboxHelper outboxHelper, Set<String> types) {
        if (types.isEmpty()) {
            throw new IllegalArgumentException("An outbox cleaner needs at least one type");
        }
        this.outboxHelper = outboxHelper;
        this.types = Set.copyOf(types);
    }

    @Override
    public void processOutboxMessage() {
        List<OutboxMessage> messages = outboxHelper.findByTypeInAndOutboxStatus(types, OutboxStatus.COMPLETED);

        if (messages.isEmpty()) {
            return;
        }

        log.info("Found {} completed outbox messages of types {} to clean up. The payloads are: {}",
                messages.size(), types,
                messages.stream().map(OutboxMessage::payload).collect(Collectors.joining("\n")));
        outboxHelper.deleteByTypeInAndOutboxStatus(types, OutboxStatus.COMPLETED);

        log.info("Deleted {} completed outbox messages of types {}", messages.size(), types);
    }
}
