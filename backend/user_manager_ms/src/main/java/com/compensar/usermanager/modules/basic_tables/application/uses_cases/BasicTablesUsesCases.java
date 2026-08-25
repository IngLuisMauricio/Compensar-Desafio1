package com.compensar.usermanager.modules.basic_tables.application.uses_cases;

import com.compensar.usermanager.modules.basic_tables.application.uses_cases.task.CreateBasicTablesUseCase;
import com.compensar.usermanager.modules.basic_tables.application.uses_cases.task.DeleteBasicTablesUseCase;
import com.compensar.usermanager.modules.basic_tables.application.uses_cases.task.GetBasicTablesUseCase;
import com.compensar.usermanager.modules.basic_tables.application.uses_cases.task.UpdateBasicTablesUseCase;
import com.compensar.usermanager.modules.basic_tables.domain.gateways.BasicTablesGateway;
import org.springframework.stereotype.Service;

@Service
public class BasicTablesUsesCases {

    public final GetBasicTablesUseCase get;
    public final CreateBasicTablesUseCase create;
    public final UpdateBasicTablesUseCase update;
    public final DeleteBasicTablesUseCase delete;

    public BasicTablesUsesCases(BasicTablesGateway gateway) {
        this.get = new GetBasicTablesUseCase(gateway);
        this.create = new CreateBasicTablesUseCase(gateway);
        this.update = new UpdateBasicTablesUseCase(gateway);
        this.delete = new DeleteBasicTablesUseCase(gateway);
    }
}
