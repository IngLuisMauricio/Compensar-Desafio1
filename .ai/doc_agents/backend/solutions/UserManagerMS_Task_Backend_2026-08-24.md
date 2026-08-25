# Implementacion backend User Manager MS - 2026-08-24

## Alcance

Se creo el microservicio `backend/user_manager_ms` para gestionar autenticacion, sesiones, tablas basicas, usuarios y empleados.

## Cambios principales

- Proyecto Spring Boot con Java 21 y Maven.
- Configuracion de PostgreSQL mediante Spring Data JPA.
- Seguridad stateless con JWT y filtro global de autenticacion.
- Respuesta estandar con `data` y `date`.
- Manejo global de errores `400`, `401`, `404` y `500`.
- Modulo `basic_tables` con CRUD para `area`, `rol`, `document_type` y `workday`.
- Modulo `employees` con CRUD para `app_user` y `employee`.
- Modulo `auth` con login, logout, validacion de token y CRUD de sesiones.
- Pruebas de integracion con H2 y MockMvc.
- Umbral JaCoCo de 90% minimo por cobertura de lineas.

## Ajustes de base de datos

Se actualizo `deployment/database/user_manager_db/01_create_schema.sql`:

- `user` se renombro a `app_user` para evitar conflicto con palabra reservada de PostgreSQL.
- `user_session.usarname` se corrigio a `username`.
- `password` se reemplazo por `password_hash`.
- Se agregaron `token`, `active` y `expires_at` para soportar login/logout y validacion de sesiones.
- Se agregaron claves foraneas entre usuarios, sesiones, empleados y tablas basicas.

## Despliegue

Se agregaron:

- `deployment/backend/Dockerfile`
- `deployment/backend/docker-compose.yml`

El compose levanta PostgreSQL 16, inicializa scripts desde `deployment/database/user_manager_db` y expone el microservicio en el puerto `8080`.

## Documentacion

Se creo `backend/user_manager_ms/docs/endpoints.md` con informacion general, autenticacion, convenciones de payload/response y ejemplos por endpoint.

## Validacion ejecutada

Comando ejecutado desde la raiz del proyecto:

```powershell
docker run --rm -v maven_repo:/root/.m2 -v "${PWD}:/workspace" -w /workspace/backend/user_manager_ms maven:3.9.9-eclipse-temurin-21 mvn verify
```

Resultado:

- Tests: 6 ejecutados, 0 fallos, 0 errores.
- Build: exitoso.
- JaCoCo: umbral de cobertura por lineas de 90% cumplido.
- Cobertura final por lineas: 92.11% (`514 / 558`).

## Notas

El entorno local no tenia `java` ni `mvn` disponibles en el PATH, por eso la validacion se ejecuto mediante Docker.
