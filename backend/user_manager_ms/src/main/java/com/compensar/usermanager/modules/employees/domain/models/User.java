package com.compensar.usermanager.modules.employees.domain.models;

public record User(
        Integer document,
        String first_name,
        String last_name,
        Integer phone,
        String email,
        String address,
        Integer id_document_type,
        Integer id_role) {
}
