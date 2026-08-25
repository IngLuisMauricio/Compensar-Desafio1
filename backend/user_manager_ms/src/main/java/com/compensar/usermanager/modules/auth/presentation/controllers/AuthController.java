package com.compensar.usermanager.modules.auth.presentation.controllers;

import com.compensar.usermanager.config.responses.Response;
import com.compensar.usermanager.modules.auth.application.uses_cases.AuthUsesCases;
import com.compensar.usermanager.modules.auth.domain.models.AuthToken;
import com.compensar.usermanager.modules.auth.domain.models.UserSession;
import com.compensar.usermanager.modules.auth.presentation.controllers.types.LoginRequest;
import com.compensar.usermanager.modules.auth.presentation.controllers.types.TokenValidationResponse;
import com.compensar.usermanager.modules.auth.presentation.controllers.types.UserSessionRequest;
import com.compensar.usermanager.modules.auth.presentation.controllers.types.UserSessionResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthUsesCases uses_cases;

    public AuthController(AuthUsesCases uses_cases) {
        this.uses_cases = uses_cases;
    }

    @PostMapping("/login")
    public Response<AuthToken> login(@Valid @RequestBody LoginRequest request) {
        return Response.ok(uses_cases.login.exec(request.username(), request.password()));
    }

    @PostMapping("/logout")
    public Response<Void> logout(@RequestHeader(HttpHeaders.AUTHORIZATION) String auth_header) {
        uses_cases.logout.exec(auth_header.substring(7));
        return Response.ok(null);
    }

    @GetMapping("/validate-token")
    public Response<TokenValidationResponse> validate_token(@RequestHeader(HttpHeaders.AUTHORIZATION) String auth_header) {
        return Response.ok(new TokenValidationResponse(uses_cases.validate_token.exec(auth_header.substring(7))));
    }

    @GetMapping("/sessions")
    public Response<List<UserSessionResponse>> get_sessions() {
        return Response.ok(uses_cases.sessions.exec_all().stream().map(this::to_response).toList());
    }

    @GetMapping("/sessions/{id}")
    public Response<UserSessionResponse> get_session(@PathVariable Integer id) {
        return Response.ok(to_response(uses_cases.sessions.exec_by_id(id)));
    }

    @PostMapping("/sessions")
    public Response<UserSessionResponse> create_session(@Valid @RequestBody UserSessionRequest request) {
        return Response.ok(to_response(uses_cases.sessions.exec_create(request.username(), request.password(), request.id_user())));
    }

    @PutMapping("/sessions/{id}")
    public Response<UserSessionResponse> update_session(@PathVariable Integer id, @Valid @RequestBody UserSessionRequest request) {
        return Response.ok(to_response(uses_cases.sessions.exec_update(
                id,
                request.username(),
                request.password(),
                request.id_user(),
                request.active())));
    }

    @DeleteMapping("/sessions/{id}")
    public Response<Void> delete_session(@PathVariable Integer id) {
        uses_cases.sessions.exec_delete(id);
        return Response.ok(null);
    }

    private UserSessionResponse to_response(UserSession session) {
        return new UserSessionResponse(
                session.id(),
                session.username(),
                session.id_user(),
                session.active(),
                session.expires_at());
    }
}
