package com.compensar.usermanager.modules.auth.presentation.controllers.types;

import java.time.OffsetDateTime;

public record UserSessionResponse(
        Integer id,
        String username,
        Integer id_user,
        Boolean active,
        OffsetDateTime expires_at) {
}
