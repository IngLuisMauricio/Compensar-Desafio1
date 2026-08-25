# app_frontend deployment layers 2026-08-25

## Alcance

Se ajusto la organizacion de `deployment` para que la raiz contenga solo las tres capas permitidas: `database`, `backend` y `frontend`.

## Ajustes realizados

- `deployment/README.md` contiene la documentacion de despliegue por capas y los comandos simples `docker compose up -d --build`.
- `deployment/frontend/docker-compose.yml` se mantiene como compose independiente de la capa frontend.
- El README se ubico en la raiz de `deployment` por instruccion explicita posterior.

## Validaciones

- `docker compose config --quiet` desde `deployment/frontend`.
- Revision de estructura: la raiz de `deployment` contiene `README.md`, `backend`, `database` y `frontend`.

## Seguridad

La capa frontend no conoce la red interna de base de datos y no contiene secretos.
