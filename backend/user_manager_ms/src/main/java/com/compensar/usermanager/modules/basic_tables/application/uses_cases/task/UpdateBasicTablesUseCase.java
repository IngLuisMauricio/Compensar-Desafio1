package com.compensar.usermanager.modules.basic_tables.application.uses_cases.task;

import com.compensar.usermanager.modules.basic_tables.domain.gateways.BasicTablesGateway;
import com.compensar.usermanager.modules.basic_tables.domain.models.BasicRecord;
import com.compensar.usermanager.modules.basic_tables.domain.models.Workday;

public class UpdateBasicTablesUseCase {

    private final BasicTablesGateway gateway;

    public UpdateBasicTablesUseCase(BasicTablesGateway gateway) {
        this.gateway = gateway;
    }

    public BasicRecord exec_area(Integer id, BasicRecord record) {
        return gateway.update_area(id, record);
    }

    public BasicRecord exec_rol(Integer id, BasicRecord record) {
        return gateway.update_rol(id, record);
    }

    public BasicRecord exec_document_type(Integer id, BasicRecord record) {
        return gateway.update_document_type(id, record);
    }

    public Workday exec_workday(Integer id, Workday workday) {
        return gateway.update_workday(id, workday);
    }
}
