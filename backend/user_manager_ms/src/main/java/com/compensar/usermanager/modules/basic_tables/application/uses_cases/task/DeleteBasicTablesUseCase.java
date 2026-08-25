package com.compensar.usermanager.modules.basic_tables.application.uses_cases.task;

import com.compensar.usermanager.modules.basic_tables.domain.gateways.BasicTablesGateway;

public class DeleteBasicTablesUseCase {

    private final BasicTablesGateway gateway;

    public DeleteBasicTablesUseCase(BasicTablesGateway gateway) {
        this.gateway = gateway;
    }

    public void exec_area(Integer id) {
        gateway.delete_area(id);
    }

    public void exec_rol(Integer id) {
        gateway.delete_rol(id);
    }

    public void exec_document_type(Integer id) {
        gateway.delete_document_type(id);
    }

    public void exec_workday(Integer id) {
        gateway.delete_workday(id);
    }
}
