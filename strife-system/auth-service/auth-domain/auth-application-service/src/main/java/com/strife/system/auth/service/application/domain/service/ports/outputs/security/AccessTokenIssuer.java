package com.strife.system.auth.service.application.domain.service.ports.outputs.security;

import com.strife.system.auth.service.application.domain.service.dto.response.UserResponse;

public interface AccessTokenIssuer {

    String issueToken(UserResponse account);
}
