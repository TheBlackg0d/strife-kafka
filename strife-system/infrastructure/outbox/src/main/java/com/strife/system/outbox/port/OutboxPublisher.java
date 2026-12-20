package com.strife.system.outbox.port;

import java.util.concurrent.CompletableFuture;

import com.strife.system.outbox.model.OutboxMessage;

/**
 * Sends one outbox message to the message bus. The returned future completes when the bus
 * has acknowledged it, or completes exceptionally when delivery failed. May also throw if the
 * message cannot be sent at all.
 */
@FunctionalInterface
public interface OutboxPublisher {

    CompletableFuture<Void> publish(OutboxMessage message);
}
