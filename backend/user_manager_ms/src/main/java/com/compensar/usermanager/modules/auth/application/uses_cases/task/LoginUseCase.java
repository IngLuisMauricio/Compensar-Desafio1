package com.compensar.usermanager.modules.auth.application.uses_cases.task;

import com.compensar.usermanager.modules.auth.domain.gateways.AuthGateway;
import com.compensar.usermanager.modules.auth.domain.models.AuthToken;

public class LoginUseCase {

    private final AuthGateway gateway;

    public LoginUseCase(AuthGateway gateway) {
        this.gateway = gateway;
    }

    public AuthToken exec(String username, String password) {
        return gateway.login(username, password);
    }
}
