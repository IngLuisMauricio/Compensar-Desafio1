package com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.repositories;

import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.RolEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepositoryDB extends JpaRepository<RolEntity, Integer> {
}
