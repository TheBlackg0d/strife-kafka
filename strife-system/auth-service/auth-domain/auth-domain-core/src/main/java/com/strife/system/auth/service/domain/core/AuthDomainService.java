package com.strife.system.auth.service.domain.core;

import com.strife.system.auth.service.domain.core.event.AccountCreatedEvent;
import com.strife.system.auth.service.domain.core.entity.Account;

public interface AuthDomainService {

    AccountCreatedEvent createAccount(Account account);

    void authenticate(Account account);
}
