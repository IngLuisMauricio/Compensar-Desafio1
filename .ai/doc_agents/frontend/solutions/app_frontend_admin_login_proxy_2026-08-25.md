# App Frontend - Proxy de login administrador 2026-08-25

## Alcance

Se ajusto la configuracion de Nginx del frontend para que el login publicado por `/api/auth/login` llegue correctamente al backend.

## Cambios realizados

- Se actualizo `deployment/frontend/nginx.conf` para reenviar el `request_uri` original hacia el origen configurado en `BACKEND_PROXY_URL`.
- Se corrigio el `.env` local ignorado del frontend para que `BACKEND_PROXY_URL` apunte al origen del backend y no incluya el prefijo `/api`.
- Se documento en `deployment/README.md` que `BACKEND_PROXY_URL` no debe incluir `/api`.

## Validacion

- Se reconstruyo la capa frontend con `docker compose -f deployment/frontend/docker-compose.yml up -d --build`.
- Se valido login por `http://localhost:4200/api/auth/login` con credenciales de administrador y respuesta con token presente.

## Seguridad

No se publicaron tokens, cadenas de conexion ni valores sensibles de archivos `.env`.
