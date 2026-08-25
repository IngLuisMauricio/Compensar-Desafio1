package com.compensar.usermanager.modules.employees.presentation.controllers.types;

import jakarta.validation.constraints.NotNull;

public record EmployeeRequest(
        @NotNull Integer id_user,
        @NotNull Integer id_area,
        @NotNull Integer id_workday) {
}
