package com.strife.system.auth.service.domain.core.entity;

import java.util.UUID;

import com.strife.system.auth.service.domain.core.valueobject.AccountId;
import com.strife.system.auth.service.domain.core.valueobject.Username;
import com.strife.system.auth.service.domain.core.valueobject.Password;
import com.strife.system.domain.entity.AggregateRoot;

public class Account extends AggregateRoot<AccountId> {

    private final Username username;

    private Password password;

    private Account(Builder builder) {
        this.username = builder.username;
        this.password = builder.password;
        super.setId(builder.id);
    }

    public void initAccount() {
        setId(new AccountId(UUID.randomUUID()));
    }

    public Username getUsername() {
        return username;
    }

    public Password getPassword() {
        return password;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Username username;
        private Password password;
        private AccountId id;

        private Builder() {
        }

        public Builder username(Username username) {
            this.username = username;
            return this;
        }

        public Builder password(Password password) {
            this.password = password;
            return this;
        }

        public Builder id(AccountId id) {
            this.id = id;
            return this;
        }

        public Account build() {
            return new Account(this);
        }
    }

    public Account changePassword(Password newPasswordHash) {
        return Account.builder()
                .id(this.getId())
                .username(this.username)
                .password(newPasswordHash)
                .build();
    }

    public void setHashPassword(String hashedPassword) {
        this.password = new Password(this.password.getPassword(), this.password.getConfirmPassword(), hashedPassword);
    }

    public void validateRegister() {
        this.password.validateConfirmPasswordMatch();
        this.username.notEmpty();
        this.username.validateLength();
    }

}
