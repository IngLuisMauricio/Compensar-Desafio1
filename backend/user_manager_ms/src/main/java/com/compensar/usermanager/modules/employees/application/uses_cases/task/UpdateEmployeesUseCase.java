package com.compensar.usermanager.modules.employees.application.uses_cases.task;

import com.compensar.usermanager.modules.employees.domain.gateways.EmployeesGateway;
import com.compensar.usermanager.modules.employees.domain.models.Employee;
import com.compensar.usermanager.modules.employees.domain.models.User;

public class UpdateEmployeesUseCase {

    private final EmployeesGateway gateway;

    public UpdateEmployeesUseCase(EmployeesGateway gateway) {
        this.gateway = gateway;
    }

    public User exec_user(Integer document, User user) {
        return gateway.update_user(document, user);
    }

    public Employee exec_employee(Integer id, Employee employee) {
        return gateway.update_employee(id, employee);
    }
}
