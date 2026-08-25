# UserManagerMS deployment layers database 2026-08-25

## Alcance

Se corrigio el despliegue para respetar el nombre original de la base de datos y mantener la raiz de `deployment` con las carpetas de capa y el README de despliegue.

## Ajustes realizados

- `deployment/database/docker-compose.yml` ya no usa Dockerfile; usa directamente la imagen `postgres:16`.
- `deployment/database/docker-compose.yml` monta `00_create_db.sql` y `01_create_schema.sql` en `/docker-entrypoint-initdb.d`.
- `deployment/database/user_manager_db/00_create_db.sql` crea la DB con variables inyectadas desde `.env`.
- `deployment/database/user_manager_db/01_create_schema.sql` se conecta a la DB usando variable inyectada desde `.env`.
- `deployment/backend/docker-compose.yml` lee las llaves de conexion desde `.env`.
- `deployment/database/scripts/create_admin_user.ps1` usa variables de entorno para resolver la conexion a DB.
- `deployment/database/.env.example` y `deployment/backend/.env.example` documentan las variables requeridas por capa.
- Se eliminaron archivos y carpetas fuera de las capas permitidas en `deployment`.

## Validaciones

- `docker compose config --quiet` desde `deployment/database`.
- `docker compose config --quiet` desde `deployment/backend`.

Resultado: configuraciones validas y valores sensibles/conexiones fuera de archivos versionados.

## Seguridad

No se agregaron secretos ni valores reales de conexion.
