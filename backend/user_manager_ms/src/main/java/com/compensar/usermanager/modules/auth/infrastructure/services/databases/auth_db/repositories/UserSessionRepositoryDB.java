package com.compensar.usermanager.modules.auth.infrastructure.services.databases.auth_db.repositories;

import com.compensar.usermanager.modules.auth.infrastructure.services.databases.auth_db.models.UserSessionEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserSessionRepositoryDB extends JpaRepository<UserSessionEntity, Integer> {

    Optional<UserSessionEntity> findByUsername(String username);
    Optional<UserSessionEntity> findByToken(String token);
}
