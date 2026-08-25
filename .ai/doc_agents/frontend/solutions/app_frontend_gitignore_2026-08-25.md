# App Frontend Gitignore 2026-08-25

## Objetivo

Configurar reglas de Git para evitar que el repositorio versione paquetes externos, caches, builds, reportes de cobertura y archivos de entorno del frontend Angular/Nx.

## Cambios aplicados

- Se creo el archivo raiz `.gitignore`.
- Se agregaron reglas para excluir `node_modules/`, `.angular/`, `.nx/`, `dist/` y `coverage/`.
- Se agregaron reglas para excluir caches de package managers, logs, reportes y archivos temporales.
- Se agregaron reglas para excluir configuraciones locales de IDE y sistema operativo.
- Se mantuvo versionable la plantilla de variables de entorno mediante excepciones para `.env.example`, `.env.template` y `.env.sample`.

## Validacion

- Se valido el estado del repositorio con `git status --short`.
- Se valido el comportamiento de ignorado con `git check-ignore`.

## Nota operativa

Si alguno de estos artefactos ya fue agregado previamente al indice de Git, se debe retirarlo del indice con `git rm --cached` sin eliminar el archivo local.
