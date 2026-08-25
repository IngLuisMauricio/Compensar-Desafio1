package com.compensar.usermanager.modules.employees.application.uses_cases;

import com.compensar.usermanager.modules.employees.application.uses_cases.task.CreateEmployeesUseCase;
import com.compensar.usermanager.modules.employees.application.uses_cases.task.DeleteEmployeesUseCase;
import com.compensar.usermanager.modules.employees.application.uses_cases.task.GetEmployeesUseCase;
import com.compensar.usermanager.modules.employees.application.uses_cases.task.UpdateEmployeesUseCase;
import com.compensar.usermanager.modules.employees.domain.gateways.EmployeesGateway;
import org.springframework.stereotype.Service;

@Service
public class EmployeesUsesCases {

    public final GetEmployeesUseCase get;
    public final CreateEmployeesUseCase create;
    public final UpdateEmployeesUseCase update;
    public final DeleteEmployeesUseCase delete;

    public EmployeesUsesCases(EmployeesGateway gateway) {
        this.get = new GetEmployeesUseCase(gateway);
        this.create = new CreateEmployeesUseCase(gateway);
        this.update = new UpdateEmployeesUseCase(gateway);
        this.delete = new DeleteEmployeesUseCase(gateway);
    }
}
