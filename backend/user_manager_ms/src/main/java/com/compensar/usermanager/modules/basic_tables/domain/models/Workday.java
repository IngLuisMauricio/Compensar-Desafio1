package com.compensar.usermanager.modules.basic_tables.domain.models;

import java.time.LocalTime;

public record Workday(Integer id, LocalTime start_hour, LocalTime end_hour, String work_days) {
}
