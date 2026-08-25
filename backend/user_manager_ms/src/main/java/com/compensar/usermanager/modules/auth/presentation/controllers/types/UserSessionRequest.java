package com.compensar.usermanager.modules.auth.presentation.controllers.types;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserSessionRequest(
        @NotBlank String username,
        @NotBlank String password,
        @NotNull Integer id_user,
        Boolean active) {
}
