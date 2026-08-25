# app_frontend refactorizacion 2026-08-25

## Alcance

Se refactorizo el frontend para reforzar Atomic Design, separar contratos de infraestructura y alinear las pantallas actuales con los contratos del backend.

## Ajustes realizados

- Se agregaron facades de aplicacion para `auth`, `basic-data` y `users`.
- Se agregaron DTOs y mappers de infraestructura para aislar los contratos HTTP de los modelos de dominio.
- Se ajusto el login para mapear la respuesta del backend y conservar el token en la sesion del frontend.
- Se ajusto usuarios/empleados para manejar `id_workday`, cargar jornadas laborales y mostrar la jornada en el listado de empleados.
- Se agrego selector de jornada laboral en el popup de empleados.
- Se ajusto el boton atomico `ck-button` para aceptar iconos semanticos usados por formularios y acciones.
- Se excluyo `.angular/**` del lint para evitar falsos positivos sobre cache local.
- Se agregaron pruebas unitarias para mappers de `auth`, `basic-data` y `users`.

## Validaciones

- `npm run lint`
  - Resultado: todos los archivos pasan lint.
- `npm test`
  - Resultado: 9 suites, 20 tests, 0 fallos.
  - Cobertura global: statements 98.27%, branches 100%, functions 95.91%, lines 98.03%.
- `npm run build`
  - Resultado: build production exitoso.

## Notas

- Las URLs del backend se mantienen en environments/servicios compartidos, sin credenciales ni secretos.
- Los documentos de verdad en `.ai/spec_agents/` no fueron modificados.
