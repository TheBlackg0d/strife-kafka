package com.strife.system.auth.service.application.domain.service.handler;

import org.springframework.stereotype.Component;
import java.util.Optional;
import com.strife.system.auth.service.domain.core.exception.DomainRessourceNotFoundException;

import lombok.extern.slf4j.Slf4j;

import com.strife.system.auth.service.domain.core.entity.Account;
import com.strife.system.auth.service.application.domain.service.dto.commands.LoggedUserCommand;

import com.strife.system.auth.service.application.domain.service.dto.commands.RegisterCommand;
import com.strife.system.auth.service.application.domain.service.dto.response.AuthResponse;
import com.strife.system.auth.service.application.domain.service.mapper.AccountDataMapper;
import com.strife.system.auth.service.application.domain.service.ports.outputs.repository.AccountRepository;

@Component
@Slf4j
public class AccountCommandHandler {

    private final AccountDataMapper accountDataMapper;

    private final AccountRepository accountRepository;

    public AccountCommandHandler(AccountDataMapper accountDataMapper, AccountRepository accountRepository) {
        this.accountDataMapper = accountDataMapper;
        this.accountRepository = accountRepository;
    }

    public AuthResponse register(RegisterCommand registerCommand) {
        log.info("Registering account with username: {}", registerCommand.username());
        Account account = accountDataMapper.registerCommandToAccount(registerCommand);

        account.validateRegister();

        account = accountRepository.save(account);

        log.info("Account registered with ID: {}", account.getId().getValue());

        return accountDataMapper.accountToAuthResponse(account);
    }

    public AuthResponse login(LoggedUserCommand loggedUserCommand) {
        log.info("Logging in account with username: {}", loggedUserCommand.username());
        Account account = accountRepository.findByUsername(loggedUserCommand.username())
                .orElseThrow(() -> new DomainRessourceNotFoundException("Account not found"));

        account.validateLogin(loggedUserCommand.password());

        log.info("Account logged in with ID: {}", account.getId().getValue());
        return accountDataMapper.accountToAuthResponse(account);
    }

}
