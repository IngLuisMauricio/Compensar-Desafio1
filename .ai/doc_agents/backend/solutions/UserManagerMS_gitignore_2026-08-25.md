# UserManagerMS Gitignore 2026-08-25

## Objetivo

Configurar reglas de Git para evitar que el repositorio versione artefactos generados, dependencias externas, archivos de entorno y datos locales del backend o del despliegue.

## Cambios aplicados

- Se creo el archivo raiz `.gitignore`.
- Se agregaron reglas para excluir archivos `.env`, secretos, llaves y certificados locales.
- Se agregaron reglas para excluir `target/`, clases y empaquetados generados por Maven/Spring Boot.
- Se agregaron reglas para excluir datos locales de Docker/PostgreSQL, dumps y backups.
- Se mantuvo versionable la plantilla de variables de entorno mediante excepciones para `.env.example`, `.env.template` y `.env.sample`.

## Validacion

- Se valido el estado del repositorio con `git status --short`.
- Se valido el comportamiento de ignorado con `git check-ignore`.

## Nota operativa

Si alguno de estos artefactos ya fue agregado previamente al indice de Git, se debe retirarlo del indice con `git rm --cached` sin eliminar el archivo local.
