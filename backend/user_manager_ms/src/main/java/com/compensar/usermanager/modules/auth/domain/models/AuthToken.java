package com.compensar.usermanager.modules.auth.domain.models;

public record AuthToken(String token, String token_type, Long expires_in_minutes) {
}
