# app_frontend runtime env values 2026-08-25

## Alcance

Se ajustaron los archivos locales ignorados por Git para que tengan valores operativos reales y no placeholders.

## Ajustes realizados

- `deployment/frontend/.env` fue actualizado localmente con valores de ejecucion.
- `frontend/src/environments/environment.development.ts` fue actualizado localmente.
- Los valores no se documentaron ni se versionaron.

## Validaciones

- Se verifico que `deployment/frontend/.env` y `frontend/src/environments/environment.development.ts` esten ignorados por Git.
- Se verifico que no contengan `change_me`.
- `docker compose config --quiet` paso desde `deployment/frontend`.

## Seguridad

Los valores reales permanecen solo en archivos ignorados.
