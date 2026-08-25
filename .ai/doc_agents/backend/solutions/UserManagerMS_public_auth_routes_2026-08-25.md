# UserManagerMS - Rutas publicas de autenticacion 2026-08-25

## Alcance

Se corrigio el control de autenticacion para que solamente login y documentacion del backend sean publicos. El resto de endpoints continua requiriendo JWT.

## Cambios realizados

- Se actualizo `JwtAuthenticationFilter` para omitir validacion JWT en `/api/auth/login`, health y rutas de documentacion Swagger/OpenAPI/Docs.
- Se actualizo `SecurityConfig` con la misma lista publica para mantener consistencia entre filtro y autorizacion HTTP.
- Se agrego `springdoc-openapi-starter-webmvc-ui` para exponer documentacion OpenAPI y Swagger UI desde el backend.
- Se agrego prueba MockMvc para validar que login funciona aunque llegue un header `Authorization` viejo o invalido.
- Se actualizo `backend/user_manager_ms/docs/endpoints.md` con las rutas publicas reales.
- Se actualizo el init de database para ejecutar `02_create_admin_user.sql` despues de crear el esquema, garantizando que el usuario administrador de aplicacion exista en bases nuevas.
- Se ajusto la carga del administrador para leer sus valores desde el `.env` ignorado por git de la capa database, sin dejar credenciales ni hashes embebidos en scripts versionables.

## Validaciones

- `mvn test` ejecutado en contenedor Maven: BUILD SUCCESS.
- Login por `http://localhost:4200/api/auth/login` validado con usuario de aplicacion `admin` y contrasena `admin`.
- Login validado tambien enviando un header `Authorization` invalido, para cubrir sesiones viejas almacenadas en navegador.

## Seguridad

No se modifico la exigencia de token para endpoints de negocio. No se publicaron tokens, llaves JWT, credenciales de base de datos, hashes de contrasena ni cadenas de conexion en archivos versionables.
