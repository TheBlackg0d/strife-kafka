package com.strife.system.auth.service.domain.core.valueobject;

import com.strife.system.auth.service.domain.core.exception.PasswordMatchException;

public class Password {

    private String password;

    private String confirmPassword;

    private String PasswordHash;

    public Password(String passwordHash) {
        this.PasswordHash = passwordHash;
        this.password = null;
        this.confirmPassword = null;
    }

    public Password(String password, String confirmPassword, String passwordHash) {
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.PasswordHash = passwordHash;
    }

    public Password(String password, String confirmPassword) {
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    public String getPassword() {
        return password;
    }

    public String getPasswordHash() {
        return PasswordHash;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void validateConfirmPasswordMatch() {
        if (!this.password.equals(this.confirmPassword)) {
            throw new PasswordMatchException("Passwords do not match");
        }
    }

    public void validatePassword(String givenPassword) {
        if (!this.password.equals(givenPassword)) {
            throw new PasswordMatchException("Password does not match");
        }
    }

}
