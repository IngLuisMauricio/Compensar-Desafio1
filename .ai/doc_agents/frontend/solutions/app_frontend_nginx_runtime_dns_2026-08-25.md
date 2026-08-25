# app_frontend nginx runtime dns 2026-08-25

## Alcance

Se corrigio el arranque del frontend para que Nginx no falle cuando el backend aun no esta disponible al iniciar el contenedor.

## Ajustes realizados

- `deployment/frontend/nginx.conf` usa el resolver DNS interno de Docker.
- El upstream de API se resuelve en tiempo de peticion mediante variable Nginx.
- `deployment/frontend/docker-compose.yml` mantiene el proxy configurado desde `.env`.
- Se retiro el contenedor huérfano del gateway anterior.

## Validaciones

- `docker compose config --quiet` desde `deployment/frontend`.
- `docker compose build` desde `deployment/frontend`.
- `docker compose up -d --build` desde `deployment/frontend`.
- Logs del contenedor frontend sin error `host not found in upstream`.
- Peticion a `/api/auth/validate-token` por el frontend respondio `401`, lo esperado sin token.

## Seguridad

No se documentaron valores reales de `.env`.
