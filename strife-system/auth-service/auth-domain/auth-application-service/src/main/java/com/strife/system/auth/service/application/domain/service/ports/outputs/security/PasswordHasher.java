package com.strife.system.auth.service.application.domain.service.ports.outputs.security;

public interface PasswordHasher {

    String hashPassword(String password);

    boolean matches(String password, String hashedPassword);
}
