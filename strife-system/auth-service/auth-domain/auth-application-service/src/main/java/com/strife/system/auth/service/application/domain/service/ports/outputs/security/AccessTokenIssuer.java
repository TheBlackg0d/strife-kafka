package com.strife.system.auth.service.application.domain.service.ports.outputs.security;

import com.strife.system.auth.service.domain.core.entity.Account;

public interface AccessTokenIssuer {

    String issueToken(Account account);
}
