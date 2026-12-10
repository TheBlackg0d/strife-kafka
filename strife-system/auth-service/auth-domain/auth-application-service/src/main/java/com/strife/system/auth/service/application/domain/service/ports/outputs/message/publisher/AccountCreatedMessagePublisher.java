package com.strife.system.auth.service.application.domain.service.ports.outputs.message.publisher;

import java.util.concurrent.CompletableFuture;

import com.strife.system.auth.service.application.domain.service.outbox.model.AccountOutboxMessage;

public interface AccountCreatedMessagePublisher {

    /**
     * Publishes the outbox message. The returned future completes when the message bus has
     * acknowledged it, or completes exceptionally when delivery failed. May also throw if the
     * message cannot be sent at all.
     */
    CompletableFuture<Void> publish(AccountOutboxMessage message);
}
