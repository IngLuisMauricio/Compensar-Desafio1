package com.compensar.usermanager.modules.auth.domain.models;

import java.time.OffsetDateTime;

public record UserSession(
        Integer id,
        String username,
        Integer id_user,
        String token,
        Boolean active,
        OffsetDateTime expires_at) {
}
