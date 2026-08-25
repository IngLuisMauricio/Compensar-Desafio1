package com.compensar.usermanager.modules.employees.application.uses_cases.task;

import com.compensar.usermanager.modules.employees.domain.gateways.EmployeesGateway;
import com.compensar.usermanager.modules.employees.domain.models.Employee;
import com.compensar.usermanager.modules.employees.domain.models.User;

public class CreateEmployeesUseCase {

    private final EmployeesGateway gateway;

    public CreateEmployeesUseCase(EmployeesGateway gateway) {
        this.gateway = gateway;
    }

    public User exec_user(User user) {
        return gateway.create_user(user);
    }

    public Employee exec_employee(Employee employee) {
        return gateway.create_employee(employee);
    }
}
