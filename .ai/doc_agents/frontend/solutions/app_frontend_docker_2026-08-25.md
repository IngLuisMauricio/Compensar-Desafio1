# App Frontend Docker 2026-08-25

## Alcance

Ajuste de conexion frontend-backend para operar mediante el gateway Nginx embebido en el contenedor frontend, sin exponer backend ni database directamente.

## Cambios implementados

- `environment.development.ts` apunta a `/api`.
- `deployment/frontend/nginx.conf` proxifica `/api/` usando la variable `BACKEND_PROXY_URL`.
- El frontend se mantiene como contenedor independiente, instala Nginx y expone la API usando variables de la capa frontend.

## Validaciones ejecutadas

- Las validaciones finales de esta topologia se ejecutan en el ajuste de deployment posterior.

## Resultado

El frontend consume el backend usando rutas relativas y el proxy Nginx de su propio contenedor.
