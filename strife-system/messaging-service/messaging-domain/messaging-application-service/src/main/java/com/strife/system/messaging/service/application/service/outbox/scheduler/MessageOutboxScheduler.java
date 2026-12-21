package com.strife.system.messaging.service.application.service.outbox.scheduler;

import java.time.Duration;
import java.util.Map;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.config.MessagingServiceConfigData;
import com.strife.system.messaging.service.application.service.helper.MessageOutboxHelper;
import com.strife.system.messaging.service.application.service.port.output.message.publisher.MessageDeletedEventPublisher;
import com.strife.system.messaging.service.application.service.port.output.message.publisher.MessageEditedEventPublisher;
import com.strife.system.messaging.service.application.service.port.output.message.publisher.MessagePostedEventPublisher;
import com.strife.system.outbox.scheduler.AbstractOutboxScheduler;

@Component
public class MessageOutboxScheduler extends AbstractOutboxScheduler {

    public MessageOutboxScheduler(MessageOutboxHelper messageOutboxHelper,
            MessagingServiceConfigData configData,
            MessagePostedEventPublisher messagePostedEventPublisher,
            MessageEditedEventPublisher messageEditedEventPublisher,
            MessageDeletedEventPublisher messageDeletedEventPublisher) {
        super(messageOutboxHelper,
                Map.of(MessageOutboxHelper.MESSAGE_POSTED_TYPE, messagePostedEventPublisher,
                        MessageOutboxHelper.MESSAGE_EDITED_TYPE, messageEditedEventPublisher,
                        MessageOutboxHelper.MESSAGE_DELETED_TYPE, messageDeletedEventPublisher),
                configData.outboxMaxRetries(),
                Duration.ofMillis(configData.outboxRetryBaseDelayMs()));
    }

    @Override
    @Scheduled(fixedDelayString = "${messaging-service.outbox-scheduler-fixed-delay}", initialDelayString = "${messaging-service.outbox-scheduler-initial-delay}")
    public void processOutboxMessage() {
        super.processOutboxMessage();
    }
}
