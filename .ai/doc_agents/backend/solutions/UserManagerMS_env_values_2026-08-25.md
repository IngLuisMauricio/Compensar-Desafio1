# UserManagerMS env values 2026-08-25

## Alcance

Se retiraron valores de conexion, DB y JWT de archivos versionados de despliegue y documentacion.

## Ajustes realizados

- `deployment/database/docker-compose.yml` lee usuario, password y nombres de DB desde `.env`.
- `deployment/backend/docker-compose.yml` lee puerto, conexion JDBC, usuario, password y JWT desde `.env`.
- `deployment/database/user_manager_db/00_create_db.sql` y `01_create_schema.sql` reciben variables por `psql`.
- `deployment/database/scripts/00_run_database_scripts.sh` inyecta variables a los scripts SQL durante la inicializacion.
- `deployment/database/scripts/create_admin_user.ps1` toma la DB desde variables de entorno.
- `deployment/database/.env.example` y `deployment/backend/.env.example` conservan solo llaves vacias.

## Validaciones

- `docker compose config --quiet` desde `deployment/database`.
- `docker compose config --quiet` desde `deployment/backend`.
- Busqueda de valores compartidos fuera de `.env`.

Resultado: configuracion valida y valores operativos ubicados en archivos ignorados por Git.
