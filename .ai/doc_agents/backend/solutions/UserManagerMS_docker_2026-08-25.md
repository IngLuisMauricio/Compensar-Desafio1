# UserManagerMS Docker 2026-08-25

## Alcance

Configuracion de despliegue Docker para el desafio Compensar con capas separadas de frontend, backend y database. El gateway HTTP no es una capa independiente: vive dentro del contenedor frontend mediante Nginx.

## Cambios implementados

- Se eliminaron archivos ejecutables de la raiz de `deployment`; cada capa mantiene su propio compose.
- Se mantuvo un Dockerfile por capa:
  - Backend: `deployment/backend/Dockerfile`
  - Frontend: `deployment/frontend/Dockerfile`
  - Database: `deployment/database/Dockerfile`
- Se agregaron compose por capa:
  - Backend: `deployment/backend/docker-compose.yml`
  - Frontend: `deployment/frontend/docker-compose.yml`
  - Database: `deployment/database/docker-compose.yml`
- El gateway Nginx queda instalado y configurado en el contenedor frontend.
- Se retiro la exposicion publica de PostgreSQL.
- Se retiro la exposicion publica directa del backend.
- Se separaron redes:
  - `frontend_net`: frontend y backend.
  - `internal_db_net`: backend y database, marcada como `internal: true`.
- Se agrego seed SQL de admin generico:
  - Usuario: `admin`
  - Contrasena: `Admin123!`
  - Archivo: `deployment/database/user_manager_db/02_create_admin_user.sql`
- Se agrego script manual para aplicar o re-aplicar el admin:
  - `deployment/database/scripts/create_admin_user.ps1`

## Puertos publicados

- Frontend: `http://localhost:4200`
- API por gateway frontend: `http://localhost:4200/api`
- Backend: sin puerto host publicado.
- Database: sin puerto host publicado.

## Validaciones ejecutadas

- `docker compose -f deployment/database/docker-compose.yml config`
- `docker compose -f deployment/backend/docker-compose.yml config`
- `docker compose -f deployment/frontend/docker-compose.yml config`
- Las validaciones finales de esta topologia se ejecutan en el ajuste de deployment posterior.

## Resultado

Las tres capas quedan modeladas como servicios independientes, con la API expuesta solo a traves del Nginx del frontend.
