package com.strife.system.auth.service.application.domain.service.dto.response;

import java.util.UUID;

public record AuthResponse(UUID refreshToken, String jwtToken, UserResponse userResponse) {

}
