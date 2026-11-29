package com.strife.system.domain.event.publisher;

import com.strife.system.domain.event.DomainEvent;

public interface DomainEventPublisher<T extends DomainEvent> {
    void publish(T event);
}
