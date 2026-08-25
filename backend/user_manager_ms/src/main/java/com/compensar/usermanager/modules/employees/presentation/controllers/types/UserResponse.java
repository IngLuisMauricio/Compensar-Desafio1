package com.compensar.usermanager.modules.employees.presentation.controllers.types;

public record UserResponse(
        Integer document,
        String first_name,
        String last_name,
        Integer phone,
        String email,
        String address,
        Integer id_document_type,
        Integer id_role) {
}
