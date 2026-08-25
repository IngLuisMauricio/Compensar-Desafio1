# UserManagerMS database runtime fix 2026-08-25

## Alcance

Se corrigio el despliegue backend/database para que el backend pueda iniciar con un volumen PostgreSQL previamente creado.

## Ajustes realizados

- Se sincronizo localmente la credencial del usuario PostgreSQL dentro del contenedor DB con el `.env` ignorado.
- Se agrego `deployment/database/user_manager_db/03_migrate_existing_schema.sql` para migrar volumenes existentes.
- Se agrego `deployment/database/scripts/apply_existing_schema_migration.ps1` para aplicar la migracion de forma idempotente.
- La migracion cubre `workday.work_days` y `employee.id_workday`.
- Se agrego `restart: unless-stopped` a las capas para tolerar orden de arranque.

## Validaciones

- `docker compose config --quiet` desde `deployment/database`.
- `docker compose config --quiet` desde `deployment/backend`.
- Backend reiniciado y Spring Boot inicio correctamente.
- Frontend pudo enrutar a backend y recibio respuesta HTTP de autenticacion esperada.

## Seguridad

No se imprimieron ni documentaron credenciales reales.
