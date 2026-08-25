# UserManagerMS Docker 2026-08-25

## Alcance

Configuracion de despliegue Docker para el desafio Compensar con capas separadas de frontend, backend, database y gateway HTTP.

## Cambios implementados

- Se creo `deployment/docker-compose.yml` como compose raiz del stack.
- Se mantuvo un Dockerfile por capa principal:
  - Backend: `deployment/backend/Dockerfile`
  - Frontend: `deployment/frontend/Dockerfile`
  - Database: `deployment/database/Dockerfile`
- Se agrego gateway Nginx en `deployment/gateway/nginx.conf`.
- Se retiro la exposicion publica de PostgreSQL.
- Se retiro la exposicion publica directa del backend.
- Se separaron redes:
  - `frontend_net`: frontend y gateway.
  - `backend_net`: gateway y backend.
  - `internal_db_net`: backend y database, marcada como `internal: true`.
- Se agrego seed SQL de admin generico:
  - Usuario: `admin`
  - Contrasena: `Admin123!`
  - Archivo: `deployment/database/user_manager_db/02_create_admin_user.sql`
- Se agrego script manual para aplicar o re-aplicar el admin:
  - `deployment/scripts/create_admin_user.ps1`

## Puertos publicados

- Frontend: `http://localhost:4200`
- Gateway backend: `http://localhost:8090/api`
- Backend: sin puerto host publicado.
- Database: sin puerto host publicado.

## Validaciones ejecutadas

- `docker compose -f deployment/docker-compose.yml config`
- `docker compose -f deployment/docker-compose.yml build`
- `docker compose -f deployment/docker-compose.yml up -d`
- `POST http://localhost:8090/api/auth/login` con `admin / Admin123!`
- `POST http://localhost:4200/api/auth/login` con `admin / Admin123!`
- `powershell -ExecutionPolicy Bypass -File .\deployment\scripts\create_admin_user.ps1`

## Resultado

Las tres imagenes principales construyen correctamente y el login funciona tanto desde el gateway como desde el proxy del frontend.
