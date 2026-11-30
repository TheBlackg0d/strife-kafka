package com.strife.system.auth.service.application.domain.service.ports.outputs.security;

import java.util.UUID;
import com.strife.system.auth.service.application.domain.service.dto.response.RefreshToken;

public interface RefreshTokenStore {

    RefreshToken create(UUID accountId);

    RefreshToken findValid(UUID token);

    RefreshToken rotate(UUID refreshOldToken);

    void revoke(UUID refreshToken);

    void revokeAll(UUID accountId);
}
