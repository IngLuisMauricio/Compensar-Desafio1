package com.compensar.usermanager.modules.auth.application.uses_cases.task;

import com.compensar.usermanager.modules.auth.domain.gateways.AuthGateway;
import com.compensar.usermanager.modules.auth.domain.models.UserSession;
import java.util.List;

public class SessionCrudUseCase {

    private final AuthGateway gateway;

    public SessionCrudUseCase(AuthGateway gateway) {
        this.gateway = gateway;
    }

    public List<UserSession> exec_all() {
        return gateway.get_sessions();
    }

    public UserSession exec_by_id(Integer id) {
        return gateway.get_session(id);
    }

    public UserSession exec_create(String username, String password, Integer id_user) {
        return gateway.create_session(username, password, id_user);
    }

    public UserSession exec_update(Integer id, String username, String password, Integer id_user, Boolean active) {
        return gateway.update_session(id, username, password, id_user, active);
    }

    public void exec_delete(Integer id) {
        gateway.delete_session(id);
    }
}
