package com.strife.system.domain.exception;

public class InvalidDomainRessourceException extends RuntimeException {

    public InvalidDomainRessourceException(String message) {
        super(message);
    }

    public InvalidDomainRessourceException(String message, Throwable cause) {
        super(message, cause);
    }

}
