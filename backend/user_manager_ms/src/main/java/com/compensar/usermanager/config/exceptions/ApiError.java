package com.compensar.usermanager.config.exceptions;

import java.time.OffsetDateTime;

public record ApiError(String message, String request_id, OffsetDateTime date) {
}
