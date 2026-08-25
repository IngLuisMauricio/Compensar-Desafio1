# App Frontend Docker 2026-08-25

## Alcance

Ajuste de conexion frontend-backend para operar mediante gateway Docker sin exponer backend ni database directamente.

## Cambios implementados

- `environment.development.ts` apunta al gateway local `http://localhost:8090/api`.
- `deployment/frontend/nginx.conf` proxifica `/api/` hacia el servicio `gateway` en la red `frontend_net`.
- El frontend se mantiene independiente del backend: no comparte red con `backend`; consume API por gateway.

## Validaciones ejecutadas

- `POST http://localhost:4200/api/auth/login` con `admin / Admin123!`

## Resultado

El frontend puede consumir el backend usando rutas relativas `/api` y el gateway interno del compose.
