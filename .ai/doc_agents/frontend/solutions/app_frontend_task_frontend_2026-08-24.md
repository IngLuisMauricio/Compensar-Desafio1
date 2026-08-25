# App Frontend Task Frontend 2026-08-24

## Alcance

Implementacion inicial del frontend para el proyecto Compensar, aplicando Angular standalone, Nx, Atomic Design y conexion con el microservicio `user_manager_ms`.

## Cambios implementados

- Base Angular/Nx para `app_web`.
- Login con usuario y contrasena contra `POST /api/auth/login`.
- Persistencia de token JWT en `SessionService`.
- Interceptor HTTP para enviar `Authorization: Bearer <token>`.
- Guard de rutas protegidas para bloquear navegacion sin sesion local.
- Shell autenticado con menu lateral como organismo reutilizable.
- CRUD de Datos Basicos:
  - Roles: `/api/basic-tables/roles`
  - Tipos de Documento: `/api/basic-tables/document-types`
  - Jornada Laboral: `/api/basic-tables/workdays`
  - Areas: `/api/basic-tables/areas`
- CRUD de Usuarios contra `/api/users`.
- CRUD de Empleados contra `/api/employees`, usando modal con selectores de usuario y area.
- Environments con `userManagerApiUrl`.
- Docker independiente para frontend en `deployment/frontend`.
- `.dockerignore` raiz para excluir dependencias, cache y builds del contexto Docker.
- Pruebas unitarias para servicios, contratos y almacenamiento de sesion con cobertura configurada al 90%.

## Decisiones

- La UI usa componentes atomicos `ck-button` y `ck-field`, tabla como molecula, menu lateral como organismo y shell como template.
- Los campos `start_hour` y `end_hour` se capturan con `input type="time"` y se envian como `HH:mm`.
- La lista de empleados muestra jornada laboral como indicador de catalogo porque el contrato backend actual de empleado solo persiste `id_user` e `id_area`.
- La imagen Docker sirve el build estatico con Nginx sin acoplarse al contenedor backend.

## Validaciones ejecutadas

- `npm install`
- `npm run build`
- `npm test`
- `npm run lint`
- `docker build -f deployment/frontend/Dockerfile -t compensar/frontend:latest .`

Resultado:

- Build Angular exitoso.
- Tests exitosos: 12 tests, 6 suites.
- Cobertura global: 98.88% statements, 100% branches, 97.29% functions, 98.64% lines.
- Lint exitoso.
- Imagen Docker `compensar/frontend:latest` construida correctamente.

## Riesgos conocidos

- Si el despliegue productivo no expone el backend bajo `/api`, se debe ajustar `environment.ts` o proveer un proxy/ingress externo.
