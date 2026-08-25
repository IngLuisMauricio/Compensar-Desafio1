# App Frontend Docker 2026-08-25

## Alcance

Ajuste de conexion frontend-backend para operar mediante el gateway Nginx embebido en el contenedor frontend, sin exponer backend ni database directamente.

## Cambios implementados

- `environment.development.ts` apunta a `/api`.
- `deployment/frontend/nginx.conf` proxifica `/api/` hacia el servicio `backend:8080` en la red `frontend_net`.
- El frontend se mantiene como contenedor independiente, instala Nginx y expone la API por `http://localhost:4200/api`.

## Validaciones ejecutadas

- Las validaciones finales de esta topologia se ejecutan en el ajuste de deployment posterior.

## Resultado

El frontend consume el backend usando rutas relativas `/api` y el proxy Nginx de su propio contenedor.
