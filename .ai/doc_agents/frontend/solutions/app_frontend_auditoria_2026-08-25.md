# App Frontend Auditoria 2026-08-25

## Alcance

Auditoria de `frontend/` y despliegue frontend contra `AGENTS.md`, `.ai/apec_agents/rules/architecture.md`, `.ai/apec_agents/rules/code-style.md` y la imagen `.ai/apec_agents/Desafio_1_Compensar.jpg`.

## Resultado general

El frontend cumple parcialmente. Existe Angular standalone con Nx, rutas lazy, guards, interceptor para token, environments, componentes por Atomic Design y menu lateral como organismo.

No obstante, hay desviaciones importantes:

- Las features no tienen capa `application`.
- Infraestructura no define DTOs ni mappers HTTP separados; consume y devuelve modelos de dominio directamente.
- La pantalla de empleados no puede mostrar jornada laboral real porque el contrato/backend no la entregan.
- El lint falla porque ESLint no ignora `.angular/**`.
- Los iconos de botones se implementan como caracteres de texto (`+`, `R`, `S`, `C`) y no como iconos de sistema.

## Hallazgos

### Alto - Empleados no muestran jornada laboral real

La pantalla calcula `workday` como texto fijo: `Disponible en catalogo` o `Sin catalogo`. No existe selector de jornada laboral en el modal ni campo `id_workday` en `Employee`.

Impacto: no se cumple completamente el requerimiento de listar datos basicos del empleado con jornada laboral ni crear la relacion seleccionando todos los datos de catalogos.

Evidencia:

- `frontend/src/app/core/users/presentation/users-page.ts`
- `frontend/src/app/core/users/domain/users.models.ts`
- `frontend/src/app/core/users/presentation/users-page.html`

### Alto - Infraestructura acoplada a modelos de dominio

`BasicDataService`, `UsersService` y `AuthService` tipan respuestas HTTP como `ApiResponse<User> | User`, `ApiResponse<Employee> | Employee`, `ApiResponse<Workday> | Workday`, etc. No hay DTOs HTTP ni mappers de contrato.

Impacto: incumple la regla de que infraestructura debe mapear DTO HTTP hacia dominio y validar datos externos antes de entregarlos a presentacion.

Evidencia:

- `frontend/src/app/core/basic-data/infrastructure/basic-data.service.ts`
- `frontend/src/app/core/users/infrastructure/users.service.ts`
- `frontend/src/app/core/auth/infrastructure/auth.service.ts`

### Medio - Falta capa `application` en features

Las capacidades `auth`, `basic-data` y `users` tienen `domain`, `infrastructure` y `presentation`, pero no `application`.

Impacto: la orquestacion queda en pages, especialmente `UsersPage`, que carga referencias, transforma filas, coordina formularios, abre modales y consume services.

### Medio - Lint falla por analizar cache Angular

`eslint.config.mjs` ignora `.nx`, `coverage`, `dist` y `node_modules`, pero no `.angular`. Durante `npm run lint`, ESLint analiza `frontend/.angular/cache/...` y falla con errores de codigo generado.

Impacto: no cumple la definicion de terminado respecto a lint.

### Bajo - Iconos de botones como letras

`CkButton` recibe `icon` como texto y las pantallas usan `+`, `R`, `S`, `C` para acciones.

Impacto: no es ideal para accesibilidad ni consistencia visual. Deberia usarse un set de iconos o nombres accesibles.

## Alineacion con imagen de arquitectura

Cumple parcialmente:

- Produccion usa `userManagerApiUrl: '/api'`.
- Nginx frontend enruta las peticiones API al backend usando variables locales ignoradas por Git.
- El frontend se comunica con backend y no con DB.

Riesgos pendientes:

- Hallazgo historico resuelto en ajuste posterior: desarrollo apuntaba a un gateway local removido; la configuracion vigente usa variables locales ignoradas por Git y el proxy Nginx del contenedor frontend.
- El contrato frontend/backend de empleado no permite representar jornada laboral.

## Validaciones ejecutadas

- `npm test`: exitoso, 12 tests pasados, cobertura global de lineas 98.64%.
- `npm run build`: exitoso.
- `npm run lint`: fallido por analisis de `frontend/.angular/cache/**`.
