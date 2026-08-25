package com.compensar.usermanager.modules.basic_tables.application.uses_cases.task;

import com.compensar.usermanager.modules.basic_tables.domain.gateways.BasicTablesGateway;
import com.compensar.usermanager.modules.basic_tables.domain.models.BasicRecord;
import com.compensar.usermanager.modules.basic_tables.domain.models.Workday;
import java.util.List;

public class GetBasicTablesUseCase {

    private final BasicTablesGateway gateway;

    public GetBasicTablesUseCase(BasicTablesGateway gateway) {
        this.gateway = gateway;
    }

    public List<BasicRecord> exec_areas() {
        return gateway.get_areas();
    }

    public BasicRecord exec_area(Integer id) {
        return gateway.get_area(id);
    }

    public List<BasicRecord> exec_roles() {
        return gateway.get_roles();
    }

    public BasicRecord exec_rol(Integer id) {
        return gateway.get_rol(id);
    }

    public List<BasicRecord> exec_document_types() {
        return gateway.get_document_types();
    }

    public BasicRecord exec_document_type(Integer id) {
        return gateway.get_document_type(id);
    }

    public List<Workday> exec_workdays() {
        return gateway.get_workdays();
    }

    public Workday exec_workday(Integer id) {
        return gateway.get_workday(id);
    }
}
