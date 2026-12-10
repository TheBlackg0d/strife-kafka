package com.strife.system.outbox;

public interface OutboxScheduler {

    void processOutboxMessage();
}
