package com.compensar.usermanager.modules.basic_tables.presentation.controllers.types;

import java.time.LocalTime;

public record WorkdayResponse(Integer id, LocalTime start_hour, LocalTime end_hour, String work_days) {
}
