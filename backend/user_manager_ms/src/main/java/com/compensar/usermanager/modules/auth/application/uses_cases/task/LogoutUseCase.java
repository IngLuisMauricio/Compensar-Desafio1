package com.compensar.usermanager.modules.auth.application.uses_cases.task;

import com.compensar.usermanager.modules.auth.domain.gateways.AuthGateway;

public class LogoutUseCase {

    private final AuthGateway gateway;

    public LogoutUseCase(AuthGateway gateway) {
        this.gateway = gateway;
    }

    public void exec(String token) {
        gateway.logout(token);
    }
}
