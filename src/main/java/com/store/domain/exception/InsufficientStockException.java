package com.store.domain.exception;

public class InsufficientStockException extends BusinessException {

    public InsufficientStockException(String product, int requested, int available) {
        super(
            "INSUFFICIENT_STOCK",
            "Stock insuficiente para " + product + ". Solicitado: " + requested + ", disponible: " + available
        );
    }
}

