package com.compensar.usermanager.config.exceptions;

public class AuthSessionError extends RuntimeException {

    public AuthSessionError(String message) {
        super(message);
    }
}
