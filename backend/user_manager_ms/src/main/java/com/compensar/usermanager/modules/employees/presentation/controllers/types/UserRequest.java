package com.compensar.usermanager.modules.employees.presentation.controllers.types;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @NotNull Integer document,
        @NotBlank @Size(max = 255) String first_name,
        @NotBlank @Size(max = 255) String last_name,
        @NotNull Integer phone,
        @Email @NotBlank @Size(max = 255) String email,
        @NotBlank @Size(max = 255) String address,
        @NotNull Integer id_document_type,
        @NotNull Integer id_role) {
}
