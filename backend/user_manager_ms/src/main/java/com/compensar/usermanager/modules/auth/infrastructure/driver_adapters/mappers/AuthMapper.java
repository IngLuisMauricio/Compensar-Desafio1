package com.compensar.usermanager.modules.auth.infrastructure.driver_adapters.mappers;

import com.compensar.usermanager.modules.auth.domain.models.UserSession;
import com.compensar.usermanager.modules.auth.infrastructure.services.databases.auth_db.models.UserSessionEntity;

public class AuthMapper {

    private AuthMapper() {
    }

    public static UserSession to_model_domain(UserSessionEntity entity) {
        return new UserSession(
                entity.getId(),
                entity.getUsername(),
                entity.getPasswordHash(),
                entity.getIdUser(),
                entity.getToken(),
                entity.getActive(),
                entity.getExpiresAt());
    }
}
