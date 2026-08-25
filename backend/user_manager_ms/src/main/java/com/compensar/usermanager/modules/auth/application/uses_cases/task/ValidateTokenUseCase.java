package com.compensar.usermanager.modules.auth.application.uses_cases.task;

import com.compensar.usermanager.modules.auth.domain.gateways.AuthGateway;

public class ValidateTokenUseCase {

    private final AuthGateway gateway;

    public ValidateTokenUseCase(AuthGateway gateway) {
        this.gateway = gateway;
    }

    public boolean exec(String token) {
        return gateway.validate_token(token);
    }
}
