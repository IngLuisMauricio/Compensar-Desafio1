# app_frontend deployment gateway 2026-08-25

## Alcance

Se ajusto la configuracion Nginx del frontend para que el gateway viva dentro del contenedor frontend. Esta capa instala y ejecuta Nginx para servir Angular y enrutar las peticiones `/api/` hacia el backend por la red interna compartida.

## Ajustes realizados

- `deployment/frontend/nginx.conf` cambio el proxy de `/api/` hacia `http://backend:8080/api/`.
- `frontend/src/environments/environment.development.ts` cambio a `/api` para no depender de un puerto gateway eliminado.
- `deployment/frontend/docker-compose.yml` permite ejecutar la capa frontend de forma independiente.
- Se agrego `deployment/frontend/docker-compose.yml` para ejecutar la capa frontend de forma independiente, conectada a la red externa `compensar-desafio1_frontend_net`.
- Se agrego `deployment/frontend/README.md` con la exposicion de servicios y los comandos de ejecucion por capas.

## Validaciones

- `docker compose -f deployment/frontend/docker-compose.yml config`.
- `docker compose -f deployment/frontend/docker-compose.yml build`.
- `npm run lint`.
- `npm test`.
- `npm run build`.

Resultado: configuracion valida, imagen frontend construida, lint limpio, build productivo correcto y pruebas con cobertura global de 98.27%.

## Notas

- No se modificaron los environments del frontend; en produccion la app sigue usando `/api`.
- No se agregaron secretos ni URLs sensibles al codigo fuente.
