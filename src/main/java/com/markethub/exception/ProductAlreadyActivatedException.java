package com.markethub.exception;

public class ProductAlreadyActivatedException extends RuntimeException {
    public ProductAlreadyActivatedException(String message) {
        super(message);
    }
}
