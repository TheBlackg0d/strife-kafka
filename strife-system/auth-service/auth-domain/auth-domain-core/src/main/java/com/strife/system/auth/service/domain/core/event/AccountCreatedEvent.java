package com.strife.system.auth.service.domain.core.event;

import java.time.ZonedDateTime;
import com.strife.system.auth.service.domain.core.entity.Account;
import com.strife.system.domain.event.DomainEvent;

public class AccountCreatedEvent implements DomainEvent<Account> {

    private final Account account;
    private final ZonedDateTime createdAt;

    public AccountCreatedEvent(Account account, ZonedDateTime createdAt) {
        this.account = account;
        this.createdAt = createdAt;
    }

    public Account getAccount() {
        return account;
    }

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }
}
