package com.compensar.usermanager.modules.basic_tables.infrastructure.driver_adapters;

import com.compensar.usermanager.config.exceptions.RecordNotFound;
import com.compensar.usermanager.modules.basic_tables.domain.gateways.BasicTablesGateway;
import com.compensar.usermanager.modules.basic_tables.domain.models.BasicRecord;
import com.compensar.usermanager.modules.basic_tables.domain.models.Workday;
import com.compensar.usermanager.modules.basic_tables.infrastructure.driver_adapters.mappers.BasicTablesMapper;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.AreaEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.DocumentTypeEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.RolEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.WorkdayEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.repositories.AreaRepositoryDB;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.repositories.DocumentTypeRepositoryDB;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.repositories.RolRepositoryDB;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.repositories.WorkdayRepositoryDB;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class BasicTablesDriverAdapter implements BasicTablesGateway {

    private final AreaRepositoryDB area_repository;
    private final RolRepositoryDB rol_repository;
    private final DocumentTypeRepositoryDB document_type_repository;
    private final WorkdayRepositoryDB workday_repository;

    public BasicTablesDriverAdapter(
            AreaRepositoryDB area_repository,
            RolRepositoryDB rol_repository,
            DocumentTypeRepositoryDB document_type_repository,
            WorkdayRepositoryDB workday_repository) {
        this.area_repository = area_repository;
        this.rol_repository = rol_repository;
        this.document_type_repository = document_type_repository;
        this.workday_repository = workday_repository;
    }

    @Override
    public List<BasicRecord> get_areas() {
        return area_repository.findAll().stream().map(BasicTablesMapper::to_model_domain).toList();
    }

    @Override
    public BasicRecord get_area(Integer id) {
        return area_repository.findById(id).map(BasicTablesMapper::to_model_domain)
                .orElseThrow(() -> new RecordNotFound("Area not found"));
    }

    @Override
    public BasicRecord create_area(BasicRecord record) {
        return BasicTablesMapper.to_model_domain(area_repository.save(BasicTablesMapper.to_area_entity(record)));
    }

    @Override
    public BasicRecord update_area(Integer id, BasicRecord record) {
        AreaEntity entity = area_repository.findById(id).orElseThrow(() -> new RecordNotFound("Area not found"));
        entity.setName(record.name());
        return BasicTablesMapper.to_model_domain(area_repository.save(entity));
    }

    @Override
    public void delete_area(Integer id) {
        if (!area_repository.existsById(id)) {
            throw new RecordNotFound("Area not found");
        }
        area_repository.deleteById(id);
    }

    @Override
    public List<BasicRecord> get_roles() {
        return rol_repository.findAll().stream().map(BasicTablesMapper::to_model_domain).toList();
    }

    @Override
    public BasicRecord get_rol(Integer id) {
        return rol_repository.findById(id).map(BasicTablesMapper::to_model_domain)
                .orElseThrow(() -> new RecordNotFound("Rol not found"));
    }

    @Override
    public BasicRecord create_rol(BasicRecord record) {
        return BasicTablesMapper.to_model_domain(rol_repository.save(BasicTablesMapper.to_rol_entity(record)));
    }

    @Override
    public BasicRecord update_rol(Integer id, BasicRecord record) {
        RolEntity entity = rol_repository.findById(id).orElseThrow(() -> new RecordNotFound("Rol not found"));
        entity.setName(record.name());
        return BasicTablesMapper.to_model_domain(rol_repository.save(entity));
    }

    @Override
    public void delete_rol(Integer id) {
        if (!rol_repository.existsById(id)) {
            throw new RecordNotFound("Rol not found");
        }
        rol_repository.deleteById(id);
    }

    @Override
    public List<BasicRecord> get_document_types() {
        return document_type_repository.findAll().stream().map(BasicTablesMapper::to_model_domain).toList();
    }

    @Override
    public BasicRecord get_document_type(Integer id) {
        return document_type_repository.findById(id).map(BasicTablesMapper::to_model_domain)
                .orElseThrow(() -> new RecordNotFound("Document type not found"));
    }

    @Override
    public BasicRecord create_document_type(BasicRecord record) {
        return BasicTablesMapper.to_model_domain(document_type_repository.save(BasicTablesMapper.to_document_type_entity(record)));
    }

    @Override
    public BasicRecord update_document_type(Integer id, BasicRecord record) {
        DocumentTypeEntity entity = document_type_repository.findById(id)
                .orElseThrow(() -> new RecordNotFound("Document type not found"));
        entity.setName(record.name());
        return BasicTablesMapper.to_model_domain(document_type_repository.save(entity));
    }

    @Override
    public void delete_document_type(Integer id) {
        if (!document_type_repository.existsById(id)) {
            throw new RecordNotFound("Document type not found");
        }
        document_type_repository.deleteById(id);
    }

    @Override
    public List<Workday> get_workdays() {
        return workday_repository.findAll().stream().map(BasicTablesMapper::to_model_domain).toList();
    }

    @Override
    public Workday get_workday(Integer id) {
        return workday_repository.findById(id).map(BasicTablesMapper::to_model_domain)
                .orElseThrow(() -> new RecordNotFound("Workday not found"));
    }

    @Override
    public Workday create_workday(Workday workday) {
        return BasicTablesMapper.to_model_domain(workday_repository.save(BasicTablesMapper.to_workday_entity(workday)));
    }

    @Override
    public Workday update_workday(Integer id, Workday workday) {
        WorkdayEntity entity = workday_repository.findById(id).orElseThrow(() -> new RecordNotFound("Workday not found"));
        entity.setStartHour(workday.start_hour());
        entity.setEndHour(workday.end_hour());
        entity.setWorkDays(workday.work_days());
        return BasicTablesMapper.to_model_domain(workday_repository.save(entity));
    }

    @Override
    public void delete_workday(Integer id) {
        if (!workday_repository.existsById(id)) {
            throw new RecordNotFound("Workday not found");
        }
        workday_repository.deleteById(id);
    }
}
