package com.strife.system.user.service.application.service.outbox.scheduler;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.stream.Collectors;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.strife.system.user.service.application.service.config.UserServiceConfigData;

import com.strife.system.outbox.OutboxScheduler;
import com.strife.system.outbox.OutboxStatus;
import com.strife.system.user.service.application.service.helper.UserOutboxHelper;
import com.strife.system.user.service.application.service.outbox.model.UserOutboxMessage;
import com.strife.system.user.service.application.service.ports.outputs.publisher.RelationshipChangedMessagePublisher;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class UserOutboxScheduler implements OutboxScheduler {

    private final UserOutboxHelper userOutboxHelper;

    private final RelationshipChangedMessagePublisher relationshipChangedMessagePublisher;

    private final int maxRetries;

    private final Duration retryBaseDelay;

    public UserOutboxScheduler(UserOutboxHelper userOutboxHelper,
            RelationshipChangedMessagePublisher relationshipChangedMessagePublisher,
            UserServiceConfigData userServiceConfigData) {
        this.userOutboxHelper = userOutboxHelper;
        this.relationshipChangedMessagePublisher = relationshipChangedMessagePublisher;
        this.maxRetries = userServiceConfigData.outboxMaxRetries();
        this.retryBaseDelay = Duration.ofMillis(userServiceConfigData.outboxRetryBaseDelayMs());
    }

    @Override
    @Scheduled(fixedDelayString = "${user-service.outbox-scheduler-fixed-delay}", initialDelayString = "${user-service.outbox-scheduler-initial-delay}")
    public void processOutboxMessage() {
        List<UserOutboxMessage> userOutboxMessages = userOutboxHelper.findMessageToSend(
                UserOutboxHelper.RELATIONSHIP_CHANGED_EVENT_TYPE,
                maxRetries,
                retryBaseDelay);
        if (userOutboxMessages.isEmpty()) {
            return;
        }

        log.info("Recieve {} user outbox messages with ids: {}, sending to message bus",
                userOutboxMessages.size(),
                userOutboxMessages.stream().map(o -> o.id().toString()).collect(Collectors.joining(",")));

        Map<UserOutboxMessage, CompletableFuture<Void>> inFlight = new LinkedHashMap<>();

        userOutboxMessages.forEach(message -> {
            try {
                inFlight.put(message, this.relationshipChangedMessagePublisher.publish(message));
            } catch (RuntimeException e) {
                log.error("Failed to publish message with id: {}", message.id(), e);
                updateOutboxStatus(message, OutboxStatus.FAILED);
            }
        });

        inFlight.forEach((message, future) -> {
            try {
                future.join();
                updateOutboxStatus(message, OutboxStatus.COMPLETED);
            } catch (CompletionException e) {
                log.error("Failed to publish message with id: {}", message.id(), e);
                updateOutboxStatus(message, OutboxStatus.FAILED);
            }
        });

    }

    private void updateOutboxStatus(UserOutboxMessage userOutboxMessage, OutboxStatus outboxStatus) {
        int retryCount = userOutboxHelper.updateOutboxStatus(userOutboxMessage, outboxStatus);
        if (outboxStatus == OutboxStatus.FAILED && retryCount >= maxRetries) {
            log.error("UserOutboxMessage {} failed {} times, giving up. It stays FAILED in user_outbox.",
                    userOutboxMessage.id(), retryCount);
        } else if (outboxStatus == OutboxStatus.FAILED) {
            log.warn("UserOutboxMessage {} failed (attempt {}/{}), will retry",
                    userOutboxMessage.id(), retryCount, maxRetries);
        } else {
            log.info("UserOutboxMessage {} is updated with outbox status: {}", userOutboxMessage.id(),
                    outboxStatus.name());
        }
    }

}
