# UserManagerMS runtime env values 2026-08-25

## Alcance

Se ajustaron los archivos locales ignorados por Git para que tengan valores operativos reales y no placeholders.

## Ajustes realizados

- `deployment/database/.env` fue actualizado localmente con valores de ejecucion.
- `deployment/backend/.env` fue actualizado localmente con valores de ejecucion y JWT.
- Los valores no se documentaron ni se versionaron.

## Validaciones

- Se verifico que `deployment/database/.env` y `deployment/backend/.env` esten ignorados por Git.
- Se verifico que no contengan `change_me`.
- `docker compose config --quiet` paso desde `deployment/database`.
- `docker compose config --quiet` paso desde `deployment/backend`.

## Seguridad

Los valores reales permanecen solo en archivos ignorados.
