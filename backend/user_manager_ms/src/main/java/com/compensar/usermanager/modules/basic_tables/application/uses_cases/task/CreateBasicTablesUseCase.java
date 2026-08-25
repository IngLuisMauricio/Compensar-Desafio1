package com.compensar.usermanager.modules.basic_tables.application.uses_cases.task;

import com.compensar.usermanager.modules.basic_tables.domain.gateways.BasicTablesGateway;
import com.compensar.usermanager.modules.basic_tables.domain.models.BasicRecord;
import com.compensar.usermanager.modules.basic_tables.domain.models.Workday;

public class CreateBasicTablesUseCase {

    private final BasicTablesGateway gateway;

    public CreateBasicTablesUseCase(BasicTablesGateway gateway) {
        this.gateway = gateway;
    }

    public BasicRecord exec_area(BasicRecord record) {
        return gateway.create_area(record);
    }

    public BasicRecord exec_rol(BasicRecord record) {
        return gateway.create_rol(record);
    }

    public BasicRecord exec_document_type(BasicRecord record) {
        return gateway.create_document_type(record);
    }

    public Workday exec_workday(Workday workday) {
        return gateway.create_workday(workday);
    }
}
