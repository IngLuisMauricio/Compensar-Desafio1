package com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.repositories;

import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.models.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepositoryDB extends JpaRepository<UserEntity, Integer> {
}
