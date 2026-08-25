package com.compensar.usermanager.modules.auth.domain.gateways;

import com.compensar.usermanager.modules.auth.domain.models.AuthToken;
import com.compensar.usermanager.modules.auth.domain.models.UserSession;
import java.util.List;

public interface AuthGateway {

    AuthToken login(String username, String password);
    void logout(String token);
    boolean validate_token(String token);
    List<UserSession> get_sessions();
    UserSession get_session(Integer id);
    UserSession create_session(String username, String password, Integer id_user);
    UserSession update_session(Integer id, String username, String password, Integer id_user, Boolean active);
    void delete_session(Integer id);
}
