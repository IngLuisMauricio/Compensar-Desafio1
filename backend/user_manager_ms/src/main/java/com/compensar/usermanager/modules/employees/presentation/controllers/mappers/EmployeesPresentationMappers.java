package com.compensar.usermanager.modules.employees.presentation.controllers.mappers;

import com.compensar.usermanager.modules.employees.domain.models.Employee;
import com.compensar.usermanager.modules.employees.domain.models.User;
import com.compensar.usermanager.modules.employees.presentation.controllers.types.EmployeeRequest;
import com.compensar.usermanager.modules.employees.presentation.controllers.types.EmployeeResponse;
import com.compensar.usermanager.modules.employees.presentation.controllers.types.UserRequest;
import com.compensar.usermanager.modules.employees.presentation.controllers.types.UserResponse;

public class EmployeesPresentationMappers {

    private EmployeesPresentationMappers() {
    }

    public static User to_model_domain(UserRequest request) {
        return new User(
                request.document(),
                request.first_name(),
                request.last_name(),
                request.phone(),
                request.email(),
                request.address(),
                request.id_document_type(),
                request.id_role());
    }

    public static Employee to_model_domain(EmployeeRequest request) {
        return new Employee(null, request.id_user(), request.id_area(), request.id_workday());
    }

    public static UserResponse to_entity_response(User model) {
        return new UserResponse(
                model.document(),
                model.first_name(),
                model.last_name(),
                model.phone(),
                model.email(),
                model.address(),
                model.id_document_type(),
                model.id_role());
    }

    public static EmployeeResponse to_entity_response(Employee model) {
        return new EmployeeResponse(model.id(), model.id_user(), model.id_area(), model.id_workday());
    }
}
