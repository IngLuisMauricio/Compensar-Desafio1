# UserManagerMS - Credenciales de administrador 2026-08-25

## Alcance

Se ajusto el script de seed del usuario administrador para garantizar el acceso funcional al login del frontend con usuario `admin` y contrasena `admin`, manteniendo el almacenamiento de contrasena como hash BCrypt.

Estas credenciales aplican exclusivamente al usuario de aplicacion usado para iniciar sesion desde el frontend. No aplican como credenciales de base de datos, llaves JWT, llaves de cifrado, usuarios Docker ni ningun otro concepto de despliegue o infraestructura.

## Cambios realizados

- Se actualizo `deployment/database/scripts/create_admin_user.ps1` para usar por defecto un hash BCrypt valido de la contrasena `admin` del usuario de aplicacion.
- Se conserva la posibilidad de sobreescribir el hash pasando explicitamente el parametro `-AdminPasswordHash` en escenarios donde se requiera rotar la credencial.
- El script SQL `deployment/database/user_manager_db/02_create_admin_user.sql` se mantiene idempotente y continua actualizando la sesion existente sin almacenar contrasenas en texto plano.

## Validaciones esperadas

- Ejecutar el script de creacion del administrador contra el contenedor de base de datos.
- Validar login con usuario `admin` y contrasena `admin` a traves de `/api/auth/login`.

## Seguridad

No se agregaron tokens, cadenas de conexion, llaves JWT ni valores de `.env` a la documentacion o al codigo fuente.
