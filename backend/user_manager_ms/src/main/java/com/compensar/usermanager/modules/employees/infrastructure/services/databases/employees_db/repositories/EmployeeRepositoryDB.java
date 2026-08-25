package com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.repositories;

import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.models.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepositoryDB extends JpaRepository<EmployeeEntity, Integer> {
}
