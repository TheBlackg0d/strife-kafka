package com.strife.system.auth.service.domain.core;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import com.strife.system.auth.service.domain.core.entity.Account;
import com.strife.system.auth.service.domain.core.event.AccountCreatedEvent;
import com.strife.system.domain.constant.DomainConstants;

public class AuthDomainServiceImpl implements AuthDomainService {

    @Override
    public AccountCreatedEvent createAccount(Account account) {
        account.validateRegister();
        account.initAccount();
        return new AccountCreatedEvent(account, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

}
