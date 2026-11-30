package com.strife.system.auth.service.security.adapter;

import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.strife.system.auth.service.application.domain.service.ports.outputs.security.PasswordHasher;

@Component
public class PasswordHasherImpl implements PasswordHasher {

    private final PasswordEncoder passwordEncoder;

    public PasswordHasherImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String hashPassword(String password) {
        return passwordEncoder.encode(password);
    }

    @Override
    public boolean matches(String password, String hashedPassword) {
        return passwordEncoder.matches(password, hashedPassword);
    }

}
