# UserManagerMS Auditoria 2026-08-25

## Alcance

Auditoria del microservicio `backend/user_manager_ms`, scripts de base de datos y despliegue asociados contra `AGENTS.md`, `.ai/apec_agents/rules/architecture.md`, `.ai/apec_agents/rules/code-style.md` y la imagen `.ai/apec_agents/Desafio_1_Compensar.jpg`.

## Resultado general

El backend cumple parcialmente la arquitectura esperada. Existen modulos de negocio separados, capas `application`, `domain`, `infrastructure` y `presentation`, gateways, driver adapters, repositorios Spring Data JPA, JWT y `Response<T>`. El despliegue vigente usa frontend con proxy Nginx, backend y database, manteniendo la DB sin puerto publico.

No obstante, hay desviaciones relevantes:

- Los controladores exponen modelos de dominio directamente como respuesta HTTP, sin DTO de respuesta ni mapper de presentacion para la mayoria de recursos.
- La estructura exigida de `presentation/config`, `routes`, `application/config`, `infrastructure/driver_adapters/config` y `services/.../config` no existe en los modulos.
- El modelo de empleado no incluye relacion con jornada laboral, por lo que no representa completamente el negocio esperado.
- Existen secretos y credenciales por defecto en configuracion versionada.

## Hallazgos

### Alto - Modelos de dominio expuestos en endpoints

La guia define dos niveles de mapping y especifica mappers de presentacion para convertir dominio a response DTO. Sin embargo, `BasicTablesController` y `EmployeesController` retornan `BasicRecord`, `Workday`, `User` y `Employee` directamente dentro de `Response<T>`.

Impacto: se acopla el contrato HTTP al dominio y cualquier cambio interno del modelo rompe el contrato publico.

Evidencia:

- `backend/user_manager_ms/src/main/java/com/compensar/usermanager/modules/basic_tables/presentation/controllers/BasicTablesController.java`
- `backend/user_manager_ms/src/main/java/com/compensar/usermanager/modules/employees/presentation/controllers/EmployeesController.java`

### Alto - Empleado sin relacion real con jornada laboral

La tabla `employee` solo contiene `id_user` e `id_area`; no existe `id_workday`. El dominio `Employee` tambien solo maneja `id_user` e `id_area`.

Impacto: el backend no puede persistir ni devolver la jornada laboral real del empleado.

Evidencia:

- `deployment/database/user_manager_db/01_create_schema.sql`
- `backend/user_manager_ms/src/main/java/com/compensar/usermanager/modules/employees/domain/models/Employee.java`

### Medio - Estructura de composicion incompleta frente a la guia

Los modulos tienen las carpetas principales, pero no tienen los archivos de composicion por capa indicados por la guia (`presentation/config/dependencies.java`, `routes/routes.java`, `application/config/dependencies.java`, `infrastructure/driver_adapters/config/dependencies.java`, `services/.../config/dependencies.java`).

Impacto: la inyeccion queda concentrada en componentes Spring y constructores, pero no replica la cadena documentada.

### Medio - Secretos y credenciales por defecto versionados

Hallazgo historico resuelto en ajuste posterior: el compose raiz fue eliminado y las credenciales quedaron por variables de entorno por capa. `application.yml` no debe contener secretos reales.

Impacto: debilita la postura de seguridad y contradice la regla de no introducir secretos o credenciales en codigo/config versionada.

Evidencia:

- Composes por capa en `deployment/database/docker-compose.yml`, `deployment/backend/docker-compose.yml` y `deployment/frontend/docker-compose.yml`
- `backend/user_manager_ms/src/main/resources/application.yml`

### Medio - `UserSession` de dominio contiene `password_hash`

Aunque el endpoint de sesiones no expone `password_hash`, el modelo de dominio `UserSession` si lo contiene. Esto mezcla informacion tecnica/sensible de persistencia con dominio.

Impacto: aumenta riesgo de exposicion accidental y hace mas dificil garantizar fronteras limpias.

### Bajo - Documentacion de endpoints usa URLs de QA/PROD de ejemplo

`docs/endpoints.md` documenta `qa.example.com` y `api.example.com`.

Impacto: no rompe ejecucion, pero no representa ambientes reales.

## Alineacion con imagen de arquitectura

Cumple parcialmente:

- Frontend y proxy Nginx viven en el mismo contenedor.
- El proxy expone rutas API usando variables de la capa frontend.
- Backend se conecta a la DB usando variables de la capa backend.
- La DB no publica puertos y vive en red interna.

Riesgos pendientes:

- Credenciales y secreto JWT por defecto en compose.
- Falta modelar jornada laboral en empleado, lo que impide completar el caso de negocio esperado.

## Validaciones ejecutadas

- Hallazgo historico: el compose raiz ya no aplica; la validacion vigente se ejecuta por capa.
- `docker run --rm -v ${PWD}/backend/user_manager_ms:/workspace -w /workspace maven:3.9.9-eclipse-temurin-21 mvn -B verify`: exitoso.
- Resultado backend: 6 tests ejecutados, 0 fallos, Jacoco indica que todos los checks de cobertura fueron cumplidos.
