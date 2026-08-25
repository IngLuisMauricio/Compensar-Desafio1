package com.compensar.usermanager.config.responses;

import java.time.OffsetDateTime;

public record Response<T>(T data, OffsetDateTime date) {

    public static <T> Response<T> ok(T data) {
        return new Response<>(data, OffsetDateTime.now());
    }
}
