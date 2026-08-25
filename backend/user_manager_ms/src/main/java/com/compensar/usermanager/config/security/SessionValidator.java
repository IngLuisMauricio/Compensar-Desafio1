package com.compensar.usermanager.config.security;

public interface SessionValidator {

    boolean is_active_token(String token);
}
