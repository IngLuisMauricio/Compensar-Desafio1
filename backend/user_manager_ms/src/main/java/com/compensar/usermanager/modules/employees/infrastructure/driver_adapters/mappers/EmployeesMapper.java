package com.compensar.usermanager.modules.employees.infrastructure.driver_adapters.mappers;

import com.compensar.usermanager.modules.employees.domain.models.Employee;
import com.compensar.usermanager.modules.employees.domain.models.User;
import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.models.EmployeeEntity;
import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.models.UserEntity;

public class EmployeesMapper {

    private EmployeesMapper() {
    }

    public static User to_model_domain(UserEntity entity) {
        return new User(
                entity.getDocument(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getPhone(),
                entity.getEmail(),
                entity.getAddress(),
                entity.getIdDocumentType(),
                entity.getIdRole());
    }

    public static UserEntity to_user_entity(User user) {
        UserEntity entity = new UserEntity();
        entity.setDocument(user.document());
        entity.setFirstName(user.first_name());
        entity.setLastName(user.last_name());
        entity.setPhone(user.phone());
        entity.setEmail(user.email());
        entity.setAddress(user.address());
        entity.setIdDocumentType(user.id_document_type());
        entity.setIdRole(user.id_role());
        return entity;
    }

    public static Employee to_model_domain(EmployeeEntity entity) {
        return new Employee(entity.getId(), entity.getIdUser(), entity.getIdArea(), entity.getIdWorkday());
    }

    public static EmployeeEntity to_employee_entity(Employee employee) {
        EmployeeEntity entity = new EmployeeEntity();
        entity.setId(employee.id());
        entity.setIdUser(employee.id_user());
        entity.setIdArea(employee.id_area());
        entity.setIdWorkday(employee.id_workday());
        return entity;
    }
}
