package com.compensar.usermanager.modules.auth.presentation.controllers.types;

public record LoginResponse(String token, String token_type, Long expires_in_minutes) {
}
