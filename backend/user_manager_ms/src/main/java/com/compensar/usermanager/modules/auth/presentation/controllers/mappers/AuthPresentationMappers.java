package com.compensar.usermanager.modules.auth.presentation.controllers.mappers;

import com.compensar.usermanager.modules.auth.domain.models.AuthToken;
import com.compensar.usermanager.modules.auth.domain.models.UserSession;
import com.compensar.usermanager.modules.auth.presentation.controllers.types.LoginResponse;
import com.compensar.usermanager.modules.auth.presentation.controllers.types.UserSessionResponse;

public class AuthPresentationMappers {

    private AuthPresentationMappers() {
    }

    public static LoginResponse to_entity_response(AuthToken token) {
        return new LoginResponse(token.token(), token.token_type(), token.expires_in_minutes());
    }

    public static UserSessionResponse to_entity_response(UserSession session) {
        return new UserSessionResponse(
                session.id(),
                session.username(),
                session.id_user(),
                session.active(),
                session.expires_at());
    }
}
