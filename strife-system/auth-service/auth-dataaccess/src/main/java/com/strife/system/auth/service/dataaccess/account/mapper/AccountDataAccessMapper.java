package com.strife.system.auth.service.dataaccess.account.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.auth.service.dataaccess.account.entity.AccountEntity;
import com.strife.system.auth.service.domain.core.entity.Account;
import com.strife.system.auth.service.domain.core.valueobject.AccountId;
import com.strife.system.auth.service.domain.core.valueobject.Password;
import com.strife.system.auth.service.domain.core.valueobject.Username;

@Component
public class AccountDataAccessMapper {

    public Account accountEntityToAccount(AccountEntity accountEntity) {
        return Account.builder()
                .id(new AccountId(accountEntity.getId()))
                .username(new Username(accountEntity.getUsername()))
                .password(new Password(accountEntity.getPassword()))
                .build();
    }

    public AccountEntity accountToAccountEntity(Account account) {
        return AccountEntity.builder()
                .id(account.getId().getValue())
                .username(account.getUsername().getName())
                .password(account.getPassword().getPasswordHash())
                .build();
    }
}
