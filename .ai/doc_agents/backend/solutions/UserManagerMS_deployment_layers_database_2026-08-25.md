# UserManagerMS deployment layers database 2026-08-25

## Alcance

Se corrigio el despliegue para respetar el nombre original de la base de datos y mantener la raiz de `deployment` solo con las carpetas de capa.

## Ajustes realizados

- `deployment/database/docker-compose.yml` fija `POSTGRES_DB: users_db`.
- `deployment/backend/docker-compose.yml` fija `SPRING_DATASOURCE_URL` hacia `jdbc:postgresql://database:5432/users_db`.
- `deployment/database/scripts/create_admin_user.ps1` usa `users_db` como base de datos por defecto.
- `deployment/database/.env.example` y `deployment/backend/.env.example` reemplazan el `.env.example` raiz.
- Se eliminaron archivos y carpetas fuera de las capas permitidas en `deployment`.

## Validaciones

- `docker compose -f deployment/database/docker-compose.yml config` con variables dummy temporales.
- `docker compose -f deployment/backend/docker-compose.yml config` con variables dummy temporales.

Resultado: configuraciones validas y nombre de DB conservado como `users_db`.

## Seguridad

No se agregaron secretos ni valores reales de conexion.
