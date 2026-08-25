package com.compensar.usermanager.modules.basic_tables.presentation.controllers.types;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalTime;

public record WorkdayRequest(
        @NotNull LocalTime start_hour,
        @NotNull LocalTime end_hour,
        @NotBlank String work_days) {
}
