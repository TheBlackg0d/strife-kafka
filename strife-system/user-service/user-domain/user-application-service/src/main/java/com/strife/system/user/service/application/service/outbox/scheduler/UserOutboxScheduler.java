package com.strife.system.user.service.application.service.outbox.scheduler;

import java.time.Duration;
import java.util.Map;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.strife.system.outbox.scheduler.AbstractOutboxScheduler;
import com.strife.system.user.service.application.service.config.UserServiceConfigData;
import com.strife.system.user.service.application.service.helper.UserOutboxHelper;
import com.strife.system.user.service.application.service.ports.outputs.publisher.RelationshipChangedMessagePublisher;

@Component
public class UserOutboxScheduler extends AbstractOutboxScheduler {

    public UserOutboxScheduler(UserOutboxHelper userOutboxHelper,
            RelationshipChangedMessagePublisher relationshipChangedMessagePublisher,
            UserServiceConfigData userServiceConfigData) {
        super(userOutboxHelper,
                Map.of(UserOutboxHelper.RELATIONSHIP_CHANGED_EVENT_TYPE, relationshipChangedMessagePublisher),
                userServiceConfigData.outboxMaxRetries(),
                Duration.ofMillis(userServiceConfigData.outboxRetryBaseDelayMs()));
    }

    @Override
    @Scheduled(fixedDelayString = "${user-service.outbox-scheduler-fixed-delay}", initialDelayString = "${user-service.outbox-scheduler-initial-delay}")
    public void processOutboxMessage() {
        super.processOutboxMessage();
    }
}
