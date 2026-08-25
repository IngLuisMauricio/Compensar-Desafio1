# App Frontend - Login sin token previo 2026-08-25

## Alcance

Se corrigio el envio de headers del frontend para que el login no dependa de una sesion previa ni envie tokens almacenados anteriormente.

## Cambios realizados

- Se actualizo `frontend/src/app/shared/services/auth-token.interceptor.ts` para no adjuntar `Authorization` a `/api/auth/login`.
- Se agrego `frontend/src/app/shared/services/auth-token.interceptor.spec.ts` para cubrir login publico y requests privados autenticados.
- Se actualizo `deployment/frontend/nginx.conf` para publicar las rutas Swagger/OpenAPI/Docs del backend sin exponer directamente el contenedor backend.

## Validaciones

- `npx nx test app_web -- --runInBand`: 10 suites y 22 tests exitosos.
- `npx nx test app_web --coverage`: cobertura global superior al 90%.
- Imagen frontend reconstruida con Docker Compose.

## Seguridad

El token se sigue adjuntando a endpoints privados. El cambio aplica solamente al endpoint de login.
