package com.compensar.usermanager.modules.employees.application.uses_cases.task;

import com.compensar.usermanager.modules.employees.domain.gateways.EmployeesGateway;
import com.compensar.usermanager.modules.employees.domain.models.Employee;
import com.compensar.usermanager.modules.employees.domain.models.User;
import java.util.List;

public class GetEmployeesUseCase {

    private final EmployeesGateway gateway;

    public GetEmployeesUseCase(EmployeesGateway gateway) {
        this.gateway = gateway;
    }

    public List<User> exec_users() {
        return gateway.get_users();
    }

    public User exec_user(Integer document) {
        return gateway.get_user(document);
    }

    public List<Employee> exec_employees() {
        return gateway.get_employees();
    }

    public Employee exec_employee(Integer id) {
        return gateway.get_employee(id);
    }
}
