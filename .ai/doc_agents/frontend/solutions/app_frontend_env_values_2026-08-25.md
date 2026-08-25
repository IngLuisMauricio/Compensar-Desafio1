# app_frontend env values 2026-08-25

## Alcance

Se retiro la configuracion operativa del frontend de archivos compartidos para ubicarla en archivos ignorados por Git.

## Ajustes realizados

- `deployment/frontend/docker-compose.yml` lee puerto y proxy backend desde `.env`.
- `deployment/frontend/nginx.conf` usa template de Nginx con `BACKEND_PROXY_URL`.
- `deployment/frontend/.env.example` conserva solo llaves vacias.
- `frontend/src/environments/environment.development.ts` queda ignorado por Git.
- Se agrego `frontend/src/environments/environment.development.example.ts` como plantilla versionable sin valores reales.

## Validaciones

- `docker compose config --quiet` desde `deployment/frontend`.
- `git check-ignore` confirma que `deployment/frontend/.env` y `frontend/src/environments/environment.development.ts` estan ignorados.
- Busqueda de valores compartidos fuera de `.env`.

Resultado: frontend parametrizado por archivos locales ignorados.
