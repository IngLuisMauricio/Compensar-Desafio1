package com.compensar.usermanager;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.compensar.usermanager.modules.auth.infrastructure.services.databases.auth_db.models.UserSessionEntity;
import com.compensar.usermanager.modules.auth.infrastructure.services.databases.auth_db.repositories.UserSessionRepositoryDB;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.AreaEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.DocumentTypeEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.RolEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.models.WorkdayEntity;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.repositories.AreaRepositoryDB;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.repositories.DocumentTypeRepositoryDB;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.repositories.RolRepositoryDB;
import com.compensar.usermanager.modules.basic_tables.infrastructure.services.databases.basic_tables_db.repositories.WorkdayRepositoryDB;
import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.models.UserEntity;
import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.repositories.EmployeeRepositoryDB;
import com.compensar.usermanager.modules.employees.infrastructure.services.databases.employees_db.repositories.UserRepositoryDB;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class UserManagerApplicationTests {

    @Autowired
    private MockMvc mock_mvc;
    @Autowired
    private ObjectMapper object_mapper;
    @Autowired
    private PasswordEncoder password_encoder;
    @Autowired
    private AreaRepositoryDB area_repository;
    @Autowired
    private RolRepositoryDB rol_repository;
    @Autowired
    private DocumentTypeRepositoryDB document_type_repository;
    @Autowired
    private WorkdayRepositoryDB workday_repository;
    @Autowired
    private UserRepositoryDB user_repository;
    @Autowired
    private EmployeeRepositoryDB employee_repository;
    @Autowired
    private UserSessionRepositoryDB session_repository;

    private String token;
    private Integer area_id;
    private Integer rol_id;
    private Integer document_type_id;
    private Integer workday_id;

    @BeforeEach
    void set_up() throws Exception {
        session_repository.deleteAll();
        employee_repository.deleteAll();
        user_repository.deleteAll();
        area_repository.deleteAll();
        rol_repository.deleteAll();
        document_type_repository.deleteAll();
        workday_repository.deleteAll();

        AreaEntity area = new AreaEntity();
        area.setName("Technology");
        area_id = area_repository.save(area).getId();

        RolEntity rol = new RolEntity();
        rol.setName("Admin");
        rol_id = rol_repository.save(rol).getId();

        DocumentTypeEntity document_type = new DocumentTypeEntity();
        document_type.setName("CC");
        document_type_id = document_type_repository.save(document_type).getId();

        WorkdayEntity workday = new WorkdayEntity();
        workday.setStartHour(LocalTime.of(8, 0));
        workday.setEndHour(LocalTime.of(17, 0));
        workday.setWorkDays("MON,TUE,WED,THU,FRI");
        workday_id = workday_repository.save(workday).getId();

        UserEntity user = new UserEntity();
        user.setDocument(1001);
        user.setFirstName("Mauro");
        user.setLastName("Perez");
        user.setPhone(300123);
        user.setEmail("mauro@example.com");
        user.setAddress("Bogota");
        user.setIdDocumentType(document_type_id);
        user.setIdRole(rol_id);
        user_repository.save(user);

        UserSessionEntity session = new UserSessionEntity();
        session.setUsername("mauro");
        session.setPasswordHash(password_encoder.encode("Password123"));
        session.setIdUser(1001);
        session.setActive(false);
        session_repository.save(session);

        token = login_token();
    }

    @Test
    void blocks_requests_without_token() throws Exception {
        mock_mvc.perform(get("/api/basic-tables/areas"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value("Unauthorized"));
    }

    @Test
    void allows_public_endpoints_without_valid_token() throws Exception {
        mock_mvc.perform(post("/api/auth/login")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer invalid-token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"mauro\",\"password\":\"Password123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.token").isNotEmpty());

        MvcResult openapi_result = mock_mvc.perform(get("/v3/api-docs")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer invalid-token"))
                .andReturn();
        assertThat(openapi_result.getResponse().getStatus()).isNotEqualTo(401);
    }

    @Test
    void logs_in_validates_and_logs_out() throws Exception {
        mock_mvc.perform(get("/api/auth/validate-token").header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.valid").value(true));

        mock_mvc.perform(post("/api/auth/logout").header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk());

        mock_mvc.perform(get("/api/auth/validate-token").header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void manages_basic_tables() throws Exception {
        MvcResult create_area = mock_mvc.perform(post("/api/basic-tables/areas")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Operations\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Operations"))
                .andReturn();
        int created_area_id = object_mapper.readTree(create_area.getResponse().getContentAsString()).at("/data/id").asInt();

        mock_mvc.perform(put("/api/basic-tables/areas/" + created_area_id)
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Operations Updated\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Operations Updated"));

        mock_mvc.perform(get("/api/basic-tables/roles").header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].name").value("Admin"));

        mock_mvc.perform(post("/api/basic-tables/document-types")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"CE\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("CE"));

        MvcResult workday = mock_mvc.perform(post("/api/basic-tables/workdays")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"start_hour\":\"08:00\",\"end_hour\":\"17:00\",\"work_days\":\"MON,TUE,WED,THU,FRI\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.start_hour").value("08:00:00"))
                .andExpect(jsonPath("$.data.work_days").value("MON,TUE,WED,THU,FRI"))
                .andReturn();
        int workday_id = object_mapper.readTree(workday.getResponse().getContentAsString()).at("/data/id").asInt();

        mock_mvc.perform(delete("/api/basic-tables/workdays/" + workday_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk());

        mock_mvc.perform(delete("/api/basic-tables/areas/" + created_area_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk());
    }

    @Test
    void manages_users_and_employees() throws Exception {
        mock_mvc.perform(put("/api/users/1001")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(user_payload(1001, "Updated")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.first_name").value("Updated"));

        MvcResult user = mock_mvc.perform(post("/api/users")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(user_payload(1002, "Laura")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.document").value(1002))
                .andReturn();
        JsonNode user_json = object_mapper.readTree(user.getResponse().getContentAsString());

        MvcResult employee = mock_mvc.perform(post("/api/employees")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(employee_payload(user_json.at("/data/document").asInt())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id_user").value(1002))
                .andExpect(jsonPath("$.data.id_workday").value(workday_id))
                .andReturn();
        int employee_id = object_mapper.readTree(employee.getResponse().getContentAsString()).at("/data/id").asInt();

        mock_mvc.perform(get("/api/employees/" + employee_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id_area").value(area_id))
                .andExpect(jsonPath("$.data.id_workday").value(workday_id));

        mock_mvc.perform(delete("/api/employees/" + employee_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk());
    }

    @Test
    void manages_user_sessions_without_exposing_password_hash() throws Exception {
        MvcResult created = mock_mvc.perform(post("/api/auth/sessions")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"laura\",\"password\":\"Password123\",\"id_user\":1001,\"active\":false}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.username").value("laura"))
                .andExpect(jsonPath("$.data.password_hash").doesNotExist())
                .andReturn();
        int session_id = object_mapper.readTree(created.getResponse().getContentAsString()).at("/data/id").asInt();

        mock_mvc.perform(get("/api/auth/sessions/" + session_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id_user").value(1001));

        mock_mvc.perform(delete("/api/auth/sessions/" + session_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk());
    }

    @Test
    void covers_remaining_crud_and_not_found_paths() throws Exception {
        MvcResult rol = mock_mvc.perform(post("/api/basic-tables/roles")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Operator\"}"))
                .andExpect(status().isOk())
                .andReturn();
        int new_rol_id = object_mapper.readTree(rol.getResponse().getContentAsString()).at("/data/id").asInt();

        mock_mvc.perform(get("/api/basic-tables/roles/" + new_rol_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Operator"));

        mock_mvc.perform(put("/api/basic-tables/roles/" + new_rol_id)
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Operator Updated\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Operator Updated"));

        MvcResult document_type = mock_mvc.perform(post("/api/basic-tables/document-types")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"PAS\"}"))
                .andExpect(status().isOk())
                .andReturn();
        int new_document_type_id = object_mapper.readTree(document_type.getResponse().getContentAsString()).at("/data/id").asInt();

        mock_mvc.perform(get("/api/basic-tables/document-types/" + new_document_type_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("PAS"));

        mock_mvc.perform(put("/api/basic-tables/document-types/" + new_document_type_id)
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"PPT\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("PPT"));

        MvcResult workday = mock_mvc.perform(post("/api/basic-tables/workdays")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"start_hour\":\"06:00\",\"end_hour\":\"14:00\",\"work_days\":\"MON,WED,FRI\"}"))
                .andExpect(status().isOk())
                .andReturn();
        int new_workday_id = object_mapper.readTree(workday.getResponse().getContentAsString()).at("/data/id").asInt();

        mock_mvc.perform(get("/api/basic-tables/workdays/" + new_workday_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.end_hour").value("14:00:00"))
                .andExpect(jsonPath("$.data.work_days").value("MON,WED,FRI"));

        mock_mvc.perform(put("/api/basic-tables/workdays/" + new_workday_id)
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"start_hour\":\"07:00\",\"end_hour\":\"15:00\",\"work_days\":\"TUE,THU,SAT\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.end_hour").value("15:00:00"))
                .andExpect(jsonPath("$.data.work_days").value("TUE,THU,SAT"));

        mock_mvc.perform(get("/api/users").header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].document").value(1001));

        mock_mvc.perform(get("/api/users/1001").header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.email").value("mauro@example.com"));

        MvcResult employee = mock_mvc.perform(post("/api/employees")
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(employee_payload(1001)))
                .andExpect(status().isOk())
                .andReturn();
        int employee_id = object_mapper.readTree(employee.getResponse().getContentAsString()).at("/data/id").asInt();

        mock_mvc.perform(get("/api/employees").header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].id").value(employee_id));

        mock_mvc.perform(put("/api/employees/" + employee_id)
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(employee_payload(1001)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(employee_id))
                .andExpect(jsonPath("$.data.id_workday").value(workday_id));

        mock_mvc.perform(get("/api/auth/sessions").header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].username").value("mauro"));

        Integer session_id = session_repository.findByUsername("mauro").orElseThrow().getId();
        mock_mvc.perform(get("/api/auth/sessions/" + session_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.username").value("mauro"));

        mock_mvc.perform(put("/api/auth/sessions/" + session_id)
                        .header(HttpHeaders.AUTHORIZATION, bearer())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"mauro\",\"password\":\"Password123\",\"id_user\":1001,\"active\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.active").value(true));

        mock_mvc.perform(get("/api/basic-tables/areas/9999").header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Area not found"));

        mock_mvc.perform(delete("/api/basic-tables/roles/" + new_rol_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk());
        mock_mvc.perform(delete("/api/basic-tables/document-types/" + new_document_type_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk());
        mock_mvc.perform(delete("/api/basic-tables/workdays/" + new_workday_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk());
        mock_mvc.perform(delete("/api/employees/" + employee_id).header(HttpHeaders.AUTHORIZATION, bearer()))
                .andExpect(status().isOk());
    }

    private String login_token() throws Exception {
        MvcResult result = mock_mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"mauro\",\"password\":\"Password123\"}"))
                .andExpect(status().isOk())
                .andReturn();
        return object_mapper.readTree(result.getResponse().getContentAsString()).at("/data/token").asText();
    }

    private String bearer() {
        return "Bearer " + token;
    }

    private String user_payload(Integer document, String first_name) {
        return """
                {
                  "document": %d,
                  "first_name": "%s",
                  "last_name": "Perez",
                  "phone": 300123,
                  "email": "%s@example.com",
                  "address": "Bogota",
                  "id_document_type": %d,
                  "id_role": %d
                }
                """.formatted(document, first_name, first_name.toLowerCase(), document_type_id, rol_id);
    }

    private String employee_payload(Integer document) {
        return """
                {
                  "id_user": %d,
                  "id_area": %d,
                  "id_workday": %d
                }
                """.formatted(document, area_id, workday_id);
    }
}
