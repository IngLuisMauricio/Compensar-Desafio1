package com.compensar.usermanager.modules.employees.infrastructure.driver_adapters;

import com.compensar.usermanager.config.exceptions.RecordNotFound;
import com.compensar.usermanager.modules.employees.domain.gateways.EmployeesGateway;
import com.compensar.usermanager.modules.employees.domain.models.Employee;
import com.compensar.usermanager.modules.employees.domain.models.User;
import com.compensar.usermanager.modules.employees.infrastructure.driver_adapters.mappers.EmployeesMapper;
import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.models.EmployeeEntity;
import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.models.UserEntity;
import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.repositories.EmployeeRepositoryDB;
import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.repositories.UserRepositoryDB;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class EmployeesDriverAdapter implements EmployeesGateway {

    private final UserRepositoryDB user_repository;
    private final EmployeeRepositoryDB employee_repository;

    public EmployeesDriverAdapter(UserRepositoryDB user_repository, EmployeeRepositoryDB employee_repository) {
        this.user_repository = user_repository;
        this.employee_repository = employee_repository;
    }

    @Override
    public List<User> get_users() {
        return user_repository.findAll().stream().map(EmployeesMapper::to_model_domain).toList();
    }

    @Override
    public User get_user(Integer document) {
        return user_repository.findById(document).map(EmployeesMapper::to_model_domain)
                .orElseThrow(() -> new RecordNotFound("User not found"));
    }

    @Override
    public User create_user(User user) {
        return EmployeesMapper.to_model_domain(user_repository.save(EmployeesMapper.to_user_entity(user)));
    }

    @Override
    public User update_user(Integer document, User user) {
        UserEntity entity = user_repository.findById(document).orElseThrow(() -> new RecordNotFound("User not found"));
        entity.setFirstName(user.first_name());
        entity.setLastName(user.last_name());
        entity.setPhone(user.phone());
        entity.setEmail(user.email());
        entity.setAddress(user.address());
        entity.setIdDocumentType(user.id_document_type());
        entity.setIdRole(user.id_role());
        return EmployeesMapper.to_model_domain(user_repository.save(entity));
    }

    @Override
    public void delete_user(Integer document) {
        if (!user_repository.existsById(document)) {
            throw new RecordNotFound("User not found");
        }
        user_repository.deleteById(document);
    }

    @Override
    public List<Employee> get_employees() {
        return employee_repository.findAll().stream().map(EmployeesMapper::to_model_domain).toList();
    }

    @Override
    public Employee get_employee(Integer id) {
        return employee_repository.findById(id).map(EmployeesMapper::to_model_domain)
                .orElseThrow(() -> new RecordNotFound("Employee not found"));
    }

    @Override
    public Employee create_employee(Employee employee) {
        return EmployeesMapper.to_model_domain(employee_repository.save(EmployeesMapper.to_employee_entity(employee)));
    }

    @Override
    public Employee update_employee(Integer id, Employee employee) {
        EmployeeEntity entity = employee_repository.findById(id).orElseThrow(() -> new RecordNotFound("Employee not found"));
        entity.setIdUser(employee.id_user());
        entity.setIdArea(employee.id_area());
        entity.setIdWorkday(employee.id_workday());
        return EmployeesMapper.to_model_domain(employee_repository.save(entity));
    }

    @Override
    public void delete_employee(Integer id) {
        if (!employee_repository.existsById(id)) {
            throw new RecordNotFound("Employee not found");
        }
        employee_repository.deleteById(id);
    }
}
