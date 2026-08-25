# UserManagerMS workday days 2026-08-25

## Alcance

Se amplio el contrato de jornada laboral para registrar los dias laborales asociados a cada jornada desde la tabla `workday`.

## Ajustes realizados

- `deployment/database/user_manager_db/01_create_schema.sql` agrega la columna `work_days VARCHAR(50) NOT NULL` en `workday`.
- El modelo de dominio `Workday`, el DTO `WorkdayRequest`, el DTO `WorkdayResponse`, la entidad JPA `WorkdayEntity` y los mappers de infraestructura/presentacion incluyen `work_days`.
- El adaptador de tablas basicas actualiza la columna `work_days` en operaciones `PUT`.
- `backend/user_manager_ms/docs/endpoints.md` documenta el nuevo campo obligatorio.
- Las pruebas de backend incluyen creacion, consulta y actualizacion de jornadas con dias laborales.

## Contrato

`work_days` usa codigos separados por coma: `MON`, `TUE`, `WED`, `THU`, `FRI`, `SAT`, `SUN`.

## Seguridad

No se agregaron secretos ni valores reales de conexion.

## Validaciones

- `docker run --rm -v maven_cache:/root/.m2 -v "${PWD}:/workspace" -w /workspace/backend/user_manager_ms maven:3.9.9-eclipse-temurin-21 mvn -B verify`.

Resultado: pruebas backend exitosas, `BUILD SUCCESS` y checks de cobertura Jacoco cumplidos.
