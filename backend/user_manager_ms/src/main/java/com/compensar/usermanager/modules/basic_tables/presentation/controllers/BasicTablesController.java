package com.compensar.usermanager.modules.basic_tables.presentation.controllers;

import com.compensar.usermanager.config.responses.Response;
import com.compensar.usermanager.modules.basic_tables.application.uses_cases.BasicTablesUsesCases;
import com.compensar.usermanager.modules.basic_tables.domain.models.BasicRecord;
import com.compensar.usermanager.modules.basic_tables.domain.models.Workday;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.mappers.BasicTablesPresentationMappers;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.types.BasicRecordRequest;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.types.WorkdayRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/basic-tables")
public class BasicTablesController {

    private final BasicTablesUsesCases uses_cases;

    public BasicTablesController(BasicTablesUsesCases uses_cases) {
        this.uses_cases = uses_cases;
    }

    @GetMapping("/areas")
    public Response<List<BasicRecord>> get_areas() {
        return Response.ok(uses_cases.get.exec_areas());
    }

    @GetMapping("/areas/{id}")
    public Response<BasicRecord> get_area(@PathVariable Integer id) {
        return Response.ok(uses_cases.get.exec_area(id));
    }

    @PostMapping("/areas")
    public Response<BasicRecord> create_area(@Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(uses_cases.create.exec_area(BasicTablesPresentationMappers.to_model_domain(request)));
    }

    @PutMapping("/areas/{id}")
    public Response<BasicRecord> update_area(@PathVariable Integer id, @Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(uses_cases.update.exec_area(id, BasicTablesPresentationMappers.to_model_domain(request)));
    }

    @DeleteMapping("/areas/{id}")
    public Response<Void> delete_area(@PathVariable Integer id) {
        uses_cases.delete.exec_area(id);
        return Response.ok(null);
    }

    @GetMapping("/roles")
    public Response<List<BasicRecord>> get_roles() {
        return Response.ok(uses_cases.get.exec_roles());
    }

    @GetMapping("/roles/{id}")
    public Response<BasicRecord> get_rol(@PathVariable Integer id) {
        return Response.ok(uses_cases.get.exec_rol(id));
    }

    @PostMapping("/roles")
    public Response<BasicRecord> create_rol(@Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(uses_cases.create.exec_rol(BasicTablesPresentationMappers.to_model_domain(request)));
    }

    @PutMapping("/roles/{id}")
    public Response<BasicRecord> update_rol(@PathVariable Integer id, @Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(uses_cases.update.exec_rol(id, BasicTablesPresentationMappers.to_model_domain(request)));
    }

    @DeleteMapping("/roles/{id}")
    public Response<Void> delete_rol(@PathVariable Integer id) {
        uses_cases.delete.exec_rol(id);
        return Response.ok(null);
    }

    @GetMapping("/document-types")
    public Response<List<BasicRecord>> get_document_types() {
        return Response.ok(uses_cases.get.exec_document_types());
    }

    @GetMapping("/document-types/{id}")
    public Response<BasicRecord> get_document_type(@PathVariable Integer id) {
        return Response.ok(uses_cases.get.exec_document_type(id));
    }

    @PostMapping("/document-types")
    public Response<BasicRecord> create_document_type(@Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(uses_cases.create.exec_document_type(BasicTablesPresentationMappers.to_model_domain(request)));
    }

    @PutMapping("/document-types/{id}")
    public Response<BasicRecord> update_document_type(@PathVariable Integer id, @Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(uses_cases.update.exec_document_type(id, BasicTablesPresentationMappers.to_model_domain(request)));
    }

    @DeleteMapping("/document-types/{id}")
    public Response<Void> delete_document_type(@PathVariable Integer id) {
        uses_cases.delete.exec_document_type(id);
        return Response.ok(null);
    }

    @GetMapping("/workdays")
    public Response<List<Workday>> get_workdays() {
        return Response.ok(uses_cases.get.exec_workdays());
    }

    @GetMapping("/workdays/{id}")
    public Response<Workday> get_workday(@PathVariable Integer id) {
        return Response.ok(uses_cases.get.exec_workday(id));
    }

    @PostMapping("/workdays")
    public Response<Workday> create_workday(@Valid @RequestBody WorkdayRequest request) {
        return Response.ok(uses_cases.create.exec_workday(BasicTablesPresentationMappers.to_model_domain(request)));
    }

    @PutMapping("/workdays/{id}")
    public Response<Workday> update_workday(@PathVariable Integer id, @Valid @RequestBody WorkdayRequest request) {
        return Response.ok(uses_cases.update.exec_workday(id, BasicTablesPresentationMappers.to_model_domain(request)));
    }

    @DeleteMapping("/workdays/{id}")
    public Response<Void> delete_workday(@PathVariable Integer id) {
        uses_cases.delete.exec_workday(id);
        return Response.ok(null);
    }
}
