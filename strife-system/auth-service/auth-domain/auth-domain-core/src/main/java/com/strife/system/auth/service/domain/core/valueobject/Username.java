package com.strife.system.auth.service.domain.core.valueobject;

import com.strife.system.auth.service.domain.core.exception.InvalidDomainRessourceException;

public class Username {

    private String name;

    public Username(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void notEmpty() {
        if (this.name == null || this.name.isEmpty()) {
            throw new InvalidDomainRessourceException("Username cannot be empty");
        }
    }

    public void validateLength() {
        if (this.name.length() < 3 || this.name.length() > 15) {
            throw new InvalidDomainRessourceException("Username must be between 3 and 15 characters");
        }
    }
}
