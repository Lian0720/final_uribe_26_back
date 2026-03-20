package com.store.domain.exception;

public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(String resource, Long id) {
        super("NOT_FOUND", resource + " con id " + id + " no encontrado");
    }
}

