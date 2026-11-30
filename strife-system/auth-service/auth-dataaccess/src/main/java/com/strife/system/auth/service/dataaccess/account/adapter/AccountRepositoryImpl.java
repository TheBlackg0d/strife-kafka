package com.strife.system.auth.service.dataaccess.account.adapter;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.auth.service.application.domain.service.ports.outputs.repository.AccountRepository;
import com.strife.system.auth.service.dataaccess.account.mapper.AccountDataAccessMapper;
import com.strife.system.auth.service.dataaccess.account.entity.AccountEntity;
import com.strife.system.auth.service.dataaccess.account.repository.AccountJpaRepository;
import com.strife.system.auth.service.domain.core.entity.Account;

@Component
public class AccountRepositoryImpl implements AccountRepository {

    private final AccountJpaRepository accountJpaRepository;
    private final AccountDataAccessMapper accountDataAccessMapper;

    public AccountRepositoryImpl(AccountJpaRepository accountJpaRepository,
            AccountDataAccessMapper accountDataAccessMapper) {
        this.accountJpaRepository = accountJpaRepository;
        this.accountDataAccessMapper = accountDataAccessMapper;
    }

    @Override
    public Optional<Account> findByUsername(String username) {
        return accountJpaRepository.findByUsername(username)
                .map(accountDataAccessMapper::accountEntityToAccount);
    }

    @Override
    public Account save(Account account) {
        AccountEntity accountEntity = accountJpaRepository.save(
                accountDataAccessMapper.accountToAccountEntity(account));
        return accountDataAccessMapper.accountEntityToAccount(accountEntity);
    }

    @Override
    public Optional<Account> findById(UUID accountId) {
        return accountJpaRepository.findById(accountId)
                .map(accountDataAccessMapper::accountEntityToAccount);
    }

}
