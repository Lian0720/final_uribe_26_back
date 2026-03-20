package com.store.domain.exception;

public class InvalidRoleException extends BusinessException {

    public InvalidRoleException(String message) {
        super("INVALID_ROLE", message);
    }
}

