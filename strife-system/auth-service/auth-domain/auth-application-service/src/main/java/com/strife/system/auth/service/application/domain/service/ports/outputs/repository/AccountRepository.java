package com.strife.system.auth.service.application.domain.service.ports.outputs.repository;

import java.util.Optional;
import java.util.UUID;

import com.strife.system.auth.service.domain.core.entity.Account;

public interface AccountRepository {

    Optional<Account> findById(UUID accountId);

    Optional<Account> findByUsername(String username);

    Account save(Account account);

}
