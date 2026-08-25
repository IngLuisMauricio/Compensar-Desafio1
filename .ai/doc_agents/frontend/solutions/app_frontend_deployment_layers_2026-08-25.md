# app_frontend deployment layers 2026-08-25

## Alcance

Se ajusto la organizacion de `deployment` para que la raiz contenga solo las tres capas permitidas: `database`, `backend` y `frontend`.

## Ajustes realizados

- `deployment/frontend/README.md` contiene la documentacion de despliegue, porque el gateway Nginx y la exposicion HTTP externa viven en la capa frontend.
- `deployment/frontend/docker-compose.yml` se mantiene como compose independiente de la capa frontend.
- Se retiro el README de la raiz de `deployment`.

## Validaciones

- `docker compose -f deployment/frontend/docker-compose.yml config`.
- Revision de estructura: la raiz de `deployment` contiene solo `backend`, `database` y `frontend`.

## Seguridad

La capa frontend no conoce la red interna de base de datos y no contiene secretos.
