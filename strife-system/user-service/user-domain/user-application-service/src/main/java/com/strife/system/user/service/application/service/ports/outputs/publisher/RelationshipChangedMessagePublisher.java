package com.strife.system.user.service.application.service.ports.outputs.publisher;

import com.strife.system.user.service.application.service.outbox.model.UserOutboxMessage;
import java.util.concurrent.CompletableFuture;

public interface RelationshipChangedMessagePublisher {

    CompletableFuture<Void> publish(UserOutboxMessage message);
}
