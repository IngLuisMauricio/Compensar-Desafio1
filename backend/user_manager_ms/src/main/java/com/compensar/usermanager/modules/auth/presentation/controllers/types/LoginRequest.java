package com.compensar.usermanager.modules.auth.presentation.controllers.types;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank String username,
        @NotBlank String password) {
}
