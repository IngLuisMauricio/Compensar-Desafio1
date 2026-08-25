# Ajuste esquema User Manager MS - 2026-08-24

## Cambio realizado

Se ajusto el script `deployment/database/user_manager_db/01_create_schema.sql` en la tabla `workday`.

## Detalle tecnico

- `start_hour` cambio de `VARCHAR(255)` a `TIME NOT NULL`.
- `end_hour` cambio de `VARCHAR` invalido a `TIME NOT NULL`.
- Se corrigio el cierre de la sentencia `CREATE TABLE workday` para usar `);`.

## Impacto

Los campos de jornada laboral ahora almacenan valores horarios nativos de PostgreSQL, por ejemplo `08:00`, `12:00` o `15:00`.

## Validacion

Se realizo validacion por inspeccion del script SQL actualizado.
