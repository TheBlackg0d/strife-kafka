package com.strife.system.auth.service.domain.core.entity;

import com.strife.system.auth.service.domain.core.valueobject.AccountId;
import com.strife.system.auth.service.domain.core.valueobject.Username;
import com.strife.system.auth.service.domain.core.valueobject.Password;
import com.strife.system.domain.entity.AggregateRoot;

public class Account extends AggregateRoot<AccountId> {

    private final Username username;

    private final Password password;

    private Account(Builder builder) {
        this.username = builder.username;
        this.password = builder.password;
        super.setId(builder.id);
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

    public void validateRegister() {
        this.password.validateConfirmPasswordMatch();
        this.username.notEmpty();
        this.username.validateLength();
    }

    public void validateLogin(String givenPassword) {
        this.password.validatePassword(givenPassword);
    }

}
