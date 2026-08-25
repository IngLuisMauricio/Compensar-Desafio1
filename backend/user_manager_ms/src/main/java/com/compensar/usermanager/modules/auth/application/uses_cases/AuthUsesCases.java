package com.compensar.usermanager.modules.auth.application.uses_cases;

import com.compensar.usermanager.modules.auth.application.uses_cases.task.LoginUseCase;
import com.compensar.usermanager.modules.auth.application.uses_cases.task.LogoutUseCase;
import com.compensar.usermanager.modules.auth.application.uses_cases.task.SessionCrudUseCase;
import com.compensar.usermanager.modules.auth.application.uses_cases.task.ValidateTokenUseCase;
import com.compensar.usermanager.modules.auth.domain.gateways.AuthGateway;
import org.springframework.stereotype.Service;

@Service
public class AuthUsesCases {

    public final LoginUseCase login;
    public final LogoutUseCase logout;
    public final ValidateTokenUseCase validate_token;
    public final SessionCrudUseCase sessions;

    public AuthUsesCases(AuthGateway gateway) {
        this.login = new LoginUseCase(gateway);
        this.logout = new LogoutUseCase(gateway);
        this.validate_token = new ValidateTokenUseCase(gateway);
        this.sessions = new SessionCrudUseCase(gateway);
    }
}
