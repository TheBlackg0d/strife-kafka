package com.strife.system.auth.service.domain.core;

import com.strife.system.auth.service.domain.core.entity.Account;
import com.strife.system.auth.service.domain.core.event.AccountCreatedEvent;

public interface AuthDomainService {
    AccountCreatedEvent createAccount(Account account);
}
