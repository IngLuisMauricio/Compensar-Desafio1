package com.compensar.usermanager.modules.basic_tables.presentation.controllers.types;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BasicRecordRequest(
        @NotBlank @Size(max = 50) String name) {
}
