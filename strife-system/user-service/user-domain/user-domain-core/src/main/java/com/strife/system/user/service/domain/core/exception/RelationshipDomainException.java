package com.strife.system.user.service.domain.core.exception;

public class RelationshipDomainException extends RuntimeException {
    public RelationshipDomainException(String message) {
        super(message);
    }

    public RelationshipDomainException(String message, Throwable cause) {
        super(message, cause);
    }
}
