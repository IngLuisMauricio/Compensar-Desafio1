package com.compensar.usermanager.modules.employees.presentation.controllers;

import com.compensar.usermanager.config.responses.Response;
import com.compensar.usermanager.modules.employees.application.uses_cases.EmployeesUsesCases;
import com.compensar.usermanager.modules.employees.presentation.controllers.mappers.EmployeesPresentationMappers;
import com.compensar.usermanager.modules.employees.presentation.controllers.types.EmployeeRequest;
import com.compensar.usermanager.modules.employees.presentation.controllers.types.EmployeeResponse;
import com.compensar.usermanager.modules.employees.presentation.controllers.types.UserRequest;
import com.compensar.usermanager.modules.employees.presentation.controllers.types.UserResponse;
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
@RequestMapping("/api")
public class EmployeesController {

    private final EmployeesUsesCases uses_cases;

    public EmployeesController(EmployeesUsesCases uses_cases) {
        this.uses_cases = uses_cases;
    }

    @GetMapping("/users")
    public Response<List<UserResponse>> get_users() {
        return Response.ok(uses_cases.get.exec_users().stream().map(EmployeesPresentationMappers::to_entity_response).toList());
    }

    @GetMapping("/users/{document}")
    public Response<UserResponse> get_user(@PathVariable Integer document) {
        return Response.ok(EmployeesPresentationMappers.to_entity_response(uses_cases.get.exec_user(document)));
    }

    @PostMapping("/users")
    public Response<UserResponse> create_user(@Valid @RequestBody UserRequest request) {
        return Response.ok(EmployeesPresentationMappers.to_entity_response(
                uses_cases.create.exec_user(EmployeesPresentationMappers.to_model_domain(request))));
    }

    @PutMapping("/users/{document}")
    public Response<UserResponse> update_user(@PathVariable Integer document, @Valid @RequestBody UserRequest request) {
        return Response.ok(EmployeesPresentationMappers.to_entity_response(
                uses_cases.update.exec_user(document, EmployeesPresentationMappers.to_model_domain(request))));
    }

    @DeleteMapping("/users/{document}")
    public Response<Void> delete_user(@PathVariable Integer document) {
        uses_cases.delete.exec_user(document);
        return Response.ok(null);
    }

    @GetMapping("/employees")
    public Response<List<EmployeeResponse>> get_employees() {
        return Response.ok(uses_cases.get.exec_employees().stream().map(EmployeesPresentationMappers::to_entity_response).toList());
    }

    @GetMapping("/employees/{id}")
    public Response<EmployeeResponse> get_employee(@PathVariable Integer id) {
        return Response.ok(EmployeesPresentationMappers.to_entity_response(uses_cases.get.exec_employee(id)));
    }

    @PostMapping("/employees")
    public Response<EmployeeResponse> create_employee(@Valid @RequestBody EmployeeRequest request) {
        return Response.ok(EmployeesPresentationMappers.to_entity_response(
                uses_cases.create.exec_employee(EmployeesPresentationMappers.to_model_domain(request))));
    }

    @PutMapping("/employees/{id}")
    public Response<EmployeeResponse> update_employee(@PathVariable Integer id, @Valid @RequestBody EmployeeRequest request) {
        return Response.ok(EmployeesPresentationMappers.to_entity_response(
                uses_cases.update.exec_employee(id, EmployeesPresentationMappers.to_model_domain(request))));
    }

    @DeleteMapping("/employees/{id}")
    public Response<Void> delete_employee(@PathVariable Integer id) {
        uses_cases.delete.exec_employee(id);
        return Response.ok(null);
    }
}
