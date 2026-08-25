package com.compensar.usermanager.modules.employees.domain.gateways;

import com.compensar.usermanager.modules.employees.domain.models.Employee;
import com.compensar.usermanager.modules.employees.domain.models.User;
import java.util.List;

public interface EmployeesGateway {

    List<User> get_users();
    User get_user(Integer document);
    User create_user(User user);
    User update_user(Integer document, User user);
    void delete_user(Integer document);

    List<Employee> get_employees();
    Employee get_employee(Integer id);
    Employee create_employee(Employee employee);
    Employee update_employee(Integer id, Employee employee);
    void delete_employee(Integer id);
}
