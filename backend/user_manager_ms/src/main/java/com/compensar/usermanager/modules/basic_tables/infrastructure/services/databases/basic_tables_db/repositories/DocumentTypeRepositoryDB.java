package com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.repositories;

import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.DocumentTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentTypeRepositoryDB extends JpaRepository<DocumentTypeEntity, Integer> {
}
