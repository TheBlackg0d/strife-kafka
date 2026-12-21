package com.strife.system.messaging.service.messaging.publisher;

import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.port.output.message.publisher.MessagePostedEventPublisher;
import com.strife.system.outbox.model.OutboxMessage;

@Component
public class MessagePostedEventKafkaPublisher implements MessagePostedEventPublisher {

    @Override
    public CompletableFuture<Void> publish(OutboxMessage message) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'publish'");
    }

}
