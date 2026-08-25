package com.compensar.usermanager.modules.auth.infrastructure.driver_adapters;

import com.compensar.usermanager.config.exceptions.AuthSessionError;
import com.compensar.usermanager.config.exceptions.RecordNotFound;
import com.compensar.usermanager.config.security.JwtService;
import com.compensar.usermanager.config.security.SessionValidator;
import com.compensar.usermanager.modules.auth.domain.gateways.AuthGateway;
import com.compensar.usermanager.modules.auth.domain.models.AuthToken;
import com.compensar.usermanager.modules.auth.domain.models.UserSession;
import com.compensar.usermanager.modules.auth.infrastructure.driver_adapters.mappers.AuthMapper;
import com.compensar.usermanager.modules.auth.infrastructure.services.databases.auth_db.models.UserSessionEntity;
import com.compensar.usermanager.modules.auth.infrastructure.services.databases.auth_db.repositories.UserSessionRepositoryDB;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AuthDriverAdapter implements AuthGateway, SessionValidator {

    private final UserSessionRepositoryDB session_repository;
    private final PasswordEncoder password_encoder;
    private final JwtService jwt_service;

    public AuthDriverAdapter(
            UserSessionRepositoryDB session_repository,
            PasswordEncoder password_encoder,
            JwtService jwt_service) {
        this.session_repository = session_repository;
        this.password_encoder = password_encoder;
        this.jwt_service = jwt_service;
    }

    @Override
    public AuthToken login(String username, String password) {
        UserSessionEntity session = session_repository.findByUsername(username)
                .orElseThrow(() -> new AuthSessionError("Invalid credentials"));
        if (!password_encoder.matches(password, session.getPasswordHash())) {
            throw new AuthSessionError("Invalid credentials");
        }
        String token = jwt_service.generate_token(username, session.getIdUser());
        session.setToken(token);
        session.setActive(true);
        session.setExpiresAt(OffsetDateTime.now().plusMinutes(jwt_service.expiration_minutes()));
        session_repository.save(session);
        return new AuthToken(token, "Bearer", jwt_service.expiration_minutes());
    }

    @Override
    public void logout(String token) {
        UserSessionEntity session = session_repository.findByToken(token)
                .orElseThrow(() -> new AuthSessionError("Unauthorized"));
        session.setActive(false);
        session.setToken(null);
        session.setExpiresAt(null);
        session_repository.save(session);
    }

    @Override
    public boolean validate_token(String token) {
        try {
            jwt_service.validate_token(token);
            return is_active_token(token);
        } catch (RuntimeException error) {
            return false;
        }
    }

    @Override
    public boolean is_active_token(String token) {
        return session_repository.findByToken(token)
                .filter(session -> Boolean.TRUE.equals(session.getActive()))
                .filter(session -> session.getExpiresAt() != null && session.getExpiresAt().isAfter(OffsetDateTime.now()))
                .isPresent();
    }

    @Override
    public List<UserSession> get_sessions() {
        return session_repository.findAll().stream().map(AuthMapper::to_model_domain).toList();
    }

    @Override
    public UserSession get_session(Integer id) {
        return session_repository.findById(id).map(AuthMapper::to_model_domain)
                .orElseThrow(() -> new RecordNotFound("Session not found"));
    }

    @Override
    public UserSession create_session(String username, String password, Integer id_user) {
        UserSessionEntity entity = new UserSessionEntity();
        entity.setUsername(username);
        entity.setPasswordHash(password_encoder.encode(password));
        entity.setIdUser(id_user);
        entity.setActive(false);
        return AuthMapper.to_model_domain(session_repository.save(entity));
    }

    @Override
    public UserSession update_session(Integer id, String username, String password, Integer id_user, Boolean active) {
        UserSessionEntity entity = session_repository.findById(id).orElseThrow(() -> new RecordNotFound("Session not found"));
        entity.setUsername(username);
        if (password != null && !password.isBlank()) {
            entity.setPasswordHash(password_encoder.encode(password));
        }
        entity.setIdUser(id_user);
        entity.setActive(Boolean.TRUE.equals(active));
        if (!Boolean.TRUE.equals(active)) {
            entity.setToken(null);
            entity.setExpiresAt(null);
        }
        return AuthMapper.to_model_domain(session_repository.save(entity));
    }

    @Override
    public void delete_session(Integer id) {
        if (!session_repository.existsById(id)) {
            throw new RecordNotFound("Session not found");
        }
        session_repository.deleteById(id);
    }
}
