package com.compensar.usermanager.config.exceptions;

public class ConnectionDbError extends RuntimeException {

    public ConnectionDbError(String message, Throwable cause) {
        super(message, cause);
    }
}
