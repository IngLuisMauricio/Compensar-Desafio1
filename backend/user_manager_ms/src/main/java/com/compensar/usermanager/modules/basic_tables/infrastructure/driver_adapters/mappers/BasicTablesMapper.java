package com.compensar.usermanager.modules.basic_tables.infrastructure.driver_adapters.mappers;

import com.compensar.usermanager.modules.basic_tables.domain.models.BasicRecord;
import com.compensar.usermanager.modules.basic_tables.domain.models.Workday;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.AreaEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.DocumentTypeEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.RolEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.WorkdayEntity;

public class BasicTablesMapper {

    private BasicTablesMapper() {
    }

    public static BasicRecord to_model_domain(AreaEntity entity) {
        return new BasicRecord(entity.getId(), entity.getName());
    }

    public static AreaEntity to_area_entity(BasicRecord record) {
        AreaEntity entity = new AreaEntity();
        entity.setId(record.id());
        entity.setName(record.name());
        return entity;
    }

    public static BasicRecord to_model_domain(RolEntity entity) {
        return new BasicRecord(entity.getId(), entity.getName());
    }

    public static RolEntity to_rol_entity(BasicRecord record) {
        RolEntity entity = new RolEntity();
        entity.setId(record.id());
        entity.setName(record.name());
        return entity;
    }

    public static BasicRecord to_model_domain(DocumentTypeEntity entity) {
        return new BasicRecord(entity.getId(), entity.getName());
    }

    public static DocumentTypeEntity to_document_type_entity(BasicRecord record) {
        DocumentTypeEntity entity = new DocumentTypeEntity();
        entity.setId(record.id());
        entity.setName(record.name());
        return entity;
    }

    public static Workday to_model_domain(WorkdayEntity entity) {
        return new Workday(entity.getId(), entity.getStartHour(), entity.getEndHour(), entity.getWorkDays());
    }

    public static WorkdayEntity to_workday_entity(Workday workday) {
        WorkdayEntity entity = new WorkdayEntity();
        entity.setId(workday.id());
        entity.setStartHour(workday.start_hour());
        entity.setEndHour(workday.end_hour());
        entity.setWorkDays(workday.work_days());
        return entity;
    }
}
