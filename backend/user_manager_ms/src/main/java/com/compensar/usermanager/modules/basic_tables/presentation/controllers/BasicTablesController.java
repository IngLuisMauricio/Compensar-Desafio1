package com.compensar.usermanager.modules.basic_tables.presentation.controllers;

import com.compensar.usermanager.config.responses.Response;
import com.compensar.usermanager.modules.basic_tables.application.uses_cases.BasicTablesUsesCases;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.mappers.BasicTablesPresentationMappers;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.types.BasicRecordRequest;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.types.BasicRecordResponse;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.types.WorkdayRequest;
import com.compensar.usermanager.modules.basic_tables.presentation.controllers.types.WorkdayResponse;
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
    public Response<List<BasicRecordResponse>> get_areas() {
        return Response.ok(uses_cases.get.exec_areas().stream().map(BasicTablesPresentationMappers::to_entity_response).toList());
    }

    @GetMapping("/areas/{id}")
    public Response<BasicRecordResponse> get_area(@PathVariable Integer id) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(uses_cases.get.exec_area(id)));
    }

    @PostMapping("/areas")
    public Response<BasicRecordResponse> create_area(@Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(
                uses_cases.create.exec_area(BasicTablesPresentationMappers.to_model_domain(request))));
    }

    @PutMapping("/areas/{id}")
    public Response<BasicRecordResponse> update_area(@PathVariable Integer id, @Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(
                uses_cases.update.exec_area(id, BasicTablesPresentationMappers.to_model_domain(request))));
    }

    @DeleteMapping("/areas/{id}")
    public Response<Void> delete_area(@PathVariable Integer id) {
        uses_cases.delete.exec_area(id);
        return Response.ok(null);
    }

    @GetMapping("/roles")
    public Response<List<BasicRecordResponse>> get_roles() {
        return Response.ok(uses_cases.get.exec_roles().stream().map(BasicTablesPresentationMappers::to_entity_response).toList());
    }

    @GetMapping("/roles/{id}")
    public Response<BasicRecordResponse> get_rol(@PathVariable Integer id) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(uses_cases.get.exec_rol(id)));
    }

    @PostMapping("/roles")
    public Response<BasicRecordResponse> create_rol(@Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(
                uses_cases.create.exec_rol(BasicTablesPresentationMappers.to_model_domain(request))));
    }

    @PutMapping("/roles/{id}")
    public Response<BasicRecordResponse> update_rol(@PathVariable Integer id, @Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(
                uses_cases.update.exec_rol(id, BasicTablesPresentationMappers.to_model_domain(request))));
    }

    @DeleteMapping("/roles/{id}")
    public Response<Void> delete_rol(@PathVariable Integer id) {
        uses_cases.delete.exec_rol(id);
        return Response.ok(null);
    }

    @GetMapping("/document-types")
    public Response<List<BasicRecordResponse>> get_document_types() {
        return Response.ok(uses_cases.get.exec_document_types().stream().map(BasicTablesPresentationMappers::to_entity_response).toList());
    }

    @GetMapping("/document-types/{id}")
    public Response<BasicRecordResponse> get_document_type(@PathVariable Integer id) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(uses_cases.get.exec_document_type(id)));
    }

    @PostMapping("/document-types")
    public Response<BasicRecordResponse> create_document_type(@Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(
                uses_cases.create.exec_document_type(BasicTablesPresentationMappers.to_model_domain(request))));
    }

    @PutMapping("/document-types/{id}")
    public Response<BasicRecordResponse> update_document_type(@PathVariable Integer id, @Valid @RequestBody BasicRecordRequest request) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(
                uses_cases.update.exec_document_type(id, BasicTablesPresentationMappers.to_model_domain(request))));
    }

    @DeleteMapping("/document-types/{id}")
    public Response<Void> delete_document_type(@PathVariable Integer id) {
        uses_cases.delete.exec_document_type(id);
        return Response.ok(null);
    }

    @GetMapping("/workdays")
    public Response<List<WorkdayResponse>> get_workdays() {
        return Response.ok(uses_cases.get.exec_workdays().stream().map(BasicTablesPresentationMappers::to_entity_response).toList());
    }

    @GetMapping("/workdays/{id}")
    public Response<WorkdayResponse> get_workday(@PathVariable Integer id) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(uses_cases.get.exec_workday(id)));
    }

    @PostMapping("/workdays")
    public Response<WorkdayResponse> create_workday(@Valid @RequestBody WorkdayRequest request) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(
                uses_cases.create.exec_workday(BasicTablesPresentationMappers.to_model_domain(request))));
    }

    @PutMapping("/workdays/{id}")
    public Response<WorkdayResponse> update_workday(@PathVariable Integer id, @Valid @RequestBody WorkdayRequest request) {
        return Response.ok(BasicTablesPresentationMappers.to_entity_response(
                uses_cases.update.exec_workday(id, BasicTablesPresentationMappers.to_model_domain(request))));
    }

    @DeleteMapping("/workdays/{id}")
    public Response<Void> delete_workday(@PathVariable Integer id) {
        uses_cases.delete.exec_workday(id);
        return Response.ok(null);
    }
}
