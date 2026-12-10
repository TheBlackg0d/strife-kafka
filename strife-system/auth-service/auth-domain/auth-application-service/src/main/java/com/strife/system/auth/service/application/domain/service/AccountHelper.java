package com.strife.system.auth.service.application.domain.service;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.auth.service.application.domain.service.dto.commands.LoggedUserCommand;
import com.strife.system.auth.service.application.domain.service.dto.commands.RegisterCommand;
import com.strife.system.auth.service.application.domain.service.mapper.AccountDataMapper;
import com.strife.system.auth.service.application.domain.service.outbox.scheduler.AccountOutboxHelper;
import com.strife.system.auth.service.application.domain.service.ports.outputs.repository.AccountRepository;
import com.strife.system.auth.service.application.domain.service.ports.outputs.security.PasswordHasher;
import com.strife.system.auth.service.domain.core.AuthDomainService;
import com.strife.system.auth.service.domain.core.entity.Account;
import com.strife.system.auth.service.domain.core.event.AccountCreatedEvent;
import com.strife.system.auth.service.domain.core.exception.DomainRessourceNotFoundException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class AccountHelper {

    private final AuthDomainService authDomainService;

    private final AccountRepository accountRepository;

    private final AccountDataMapper accountDataMapper;

    private final AccountOutboxHelper accountOutboxHelper;

    private final PasswordHasher passwordHasher;

    public AccountHelper(AuthDomainService authDomainService, AccountRepository accountRepository,
            AccountDataMapper accountDataMapper, AccountOutboxHelper accountOutboxHelper,
            PasswordHasher passwordHasher) {
        this.authDomainService = authDomainService;
        this.accountRepository = accountRepository;
        this.accountDataMapper = accountDataMapper;
        this.accountOutboxHelper = accountOutboxHelper;
        this.passwordHasher = passwordHasher;
    }

    @Transactional
    public Account persistAccount(RegisterCommand registerCommand) {
        Account account = accountDataMapper.registerCommandToAccount(registerCommand);

        AccountCreatedEvent accountCreatedEvent = authDomainService.createAccount(account);

        String hashedPassword = passwordHasher.hashPassword(account.getPassword().getPassword());
        account.setHashPassword(hashedPassword);

        Account savedAccount = accountRepository.save(account);

        // Same transaction as the account insert: either both rows are written or neither.
        accountOutboxHelper.saveAccountCreatedOutboxMessage(
                accountDataMapper.accountCreatedEventToAccountCreatedEventPayload(accountCreatedEvent));

        return savedAccount;
    }

    @Transactional
    public Account loginAccount(LoggedUserCommand loggedUserCommand) {
        log.info("Logging in account with username: {}", loggedUserCommand.username());
        Account account = accountRepository.findByUsername(loggedUserCommand.username())
                .orElseThrow(() -> new DomainRessourceNotFoundException("Invalid credentials"));

        boolean passwordMatches = passwordHasher.matches(loggedUserCommand.password(),
                account.getPassword().getPasswordHash());

        if (!passwordMatches) {
            throw new DomainRessourceNotFoundException("Invalid credentials");
        }
        return account;
    }

    @Transactional
    public Account findAccountById(UUID accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new DomainRessourceNotFoundException("Account not found"));
    }

}
