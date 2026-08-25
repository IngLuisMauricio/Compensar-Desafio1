package com.compensar.usermanager.modules.employees.application.uses_cases.task;

import com.compensar.usermanager.modules.employees.domain.gateways.EmployeesGateway;

public class DeleteEmployeesUseCase {

    private final EmployeesGateway gateway;

    public DeleteEmployeesUseCase(EmployeesGateway gateway) {
        this.gateway = gateway;
    }

    public void exec_user(Integer document) {
        gateway.delete_user(document);
    }

    public void exec_employee(Integer id) {
        gateway.delete_employee(id);
    }
}
