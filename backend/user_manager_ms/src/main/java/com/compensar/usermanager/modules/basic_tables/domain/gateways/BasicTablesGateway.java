package com.compensar.usermanager.modules.basic_tables.domain.gateways;

import com.compensar.usermanager.modules.basic_tables.domain.models.BasicRecord;
import com.compensar.usermanager.modules.basic_tables.domain.models.Workday;
import java.util.List;

public interface BasicTablesGateway {

    List<BasicRecord> get_areas();
    BasicRecord get_area(Integer id);
    BasicRecord create_area(BasicRecord record);
    BasicRecord update_area(Integer id, BasicRecord record);
    void delete_area(Integer id);

    List<BasicRecord> get_roles();
    BasicRecord get_rol(Integer id);
    BasicRecord create_rol(BasicRecord record);
    BasicRecord update_rol(Integer id, BasicRecord record);
    void delete_rol(Integer id);

    List<BasicRecord> get_document_types();
    BasicRecord get_document_type(Integer id);
    BasicRecord create_document_type(BasicRecord record);
    BasicRecord update_document_type(Integer id, BasicRecord record);
    void delete_document_type(Integer id);

    List<Workday> get_workdays();
    Workday get_workday(Integer id);
    Workday create_workday(Workday workday);
    Workday update_workday(Integer id, Workday workday);
    void delete_workday(Integer id);
}
