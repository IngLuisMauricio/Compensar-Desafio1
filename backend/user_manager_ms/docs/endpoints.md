# User Manager MS - Endpoints

Microservicio para autenticacion, sesiones, usuarios, empleados y tablas basicas de empleados.

## 1. Informacion General

- Local: `http://localhost:8080`
- QA: `https://qa.example.com/user-manager-ms`
- PROD: `https://api.example.com/user-manager-ms`
- Base URL local: `http://localhost:8080/api`

### Autenticacion

No requiere autenticacion:

| Metodo | Ruta |
|---|---|
| POST | `/api/auth/login` |
| GET | `/swagger-ui.html` |
| GET | `/swagger-ui/**` |
| GET | `/v3/api-docs` |
| GET | `/v3/api-docs/**` |
| GET | `/docs` |
| GET | `/docs/**` |
| GET | `/openapi` |
| GET | `/openapi/**` |

Los endpoints de login y documentacion ignoran cualquier header `Authorization` previo o vencido. Todas las demas rutas requieren header:

```http
Authorization: Bearer <jwt>
```

Respuesta cuando no hay sesion valida:

```json
{"message":"Unauthorized","request_id":"...","date":"..."}
```

### Headers

Obligatorios para endpoints protegidos:

| Header | Descripcion |
|---|---|
| `Authorization` | Token JWT en formato `Bearer <token>` |

Opcionales:

| Header | Descripcion |
|---|---|
| `X-Request-ID` | Identificador externo de trazabilidad |

### Convencion de Payload

- `GET`: parametros por path; no requiere body.
- `POST`: body JSON con campos obligatorios del recurso.
- `PUT`: body JSON completo del recurso actualizable.
- `DELETE`: identificador por path; no requiere body.

### Convencion de Response

Respuesta exitosa:

```json
{
  "data": { },
  "date": "2026-08-24T08:00:00-05:00"
}
```

En listados `data` es un arreglo. En eliminaciones exitosas `data` es `null`.

### Codigos de Error

| Codigo | Cuando ocurre |
|---|---|
| 400 | Payload invalido o campos requeridos ausentes |
| 401 | Token ausente, invalido, expirado o sesion inactiva |
| 404 | Registro no encontrado |
| 500 | Error no controlado del servidor |

## 2. Indice de Modulos

| # | Modulo | Nombre en espanol | Prefijo | FK | Tiene Change Status |
|---|---|---|---|---|---|
| 1 | Basic Tables | Tablas basicas | `/api/basic-tables` | No | No |
| 2 | Employees | Empleados y usuarios | `/api/users`, `/api/employees` | Si | No |
| 3 | Auth | Autenticacion y sesiones | `/api/auth` | Si | Si, sesiones activas |

## 3. Modulo Basic Tables

Gestiona `area`, `rol`, `document_type` y `workday`.

### Resumen

| Metodo | Ruta | Descripcion |
|---|---|---|
| GET | `/api/basic-tables/areas` | Lista areas |
| GET | `/api/basic-tables/areas/{id}` | Consulta un area |
| POST | `/api/basic-tables/areas` | Crea un area |
| PUT | `/api/basic-tables/areas/{id}` | Actualiza un area |
| DELETE | `/api/basic-tables/areas/{id}` | Elimina un area |
| GET | `/api/basic-tables/roles` | Lista roles |
| GET | `/api/basic-tables/roles/{id}` | Consulta un rol |
| POST | `/api/basic-tables/roles` | Crea un rol |
| PUT | `/api/basic-tables/roles/{id}` | Actualiza un rol |
| DELETE | `/api/basic-tables/roles/{id}` | Elimina un rol |
| GET | `/api/basic-tables/document-types` | Lista tipos de documento |
| GET | `/api/basic-tables/document-types/{id}` | Consulta un tipo de documento |
| POST | `/api/basic-tables/document-types` | Crea un tipo de documento |
| PUT | `/api/basic-tables/document-types/{id}` | Actualiza un tipo de documento |
| DELETE | `/api/basic-tables/document-types/{id}` | Elimina un tipo de documento |
| GET | `/api/basic-tables/workdays` | Lista jornadas |
| GET | `/api/basic-tables/workdays/{id}` | Consulta una jornada |
| POST | `/api/basic-tables/workdays` | Crea una jornada |
| PUT | `/api/basic-tables/workdays/{id}` | Actualiza una jornada |
| DELETE | `/api/basic-tables/workdays/{id}` | Elimina una jornada |

### Ejemplos

Request area, rol o document type:

```json
{"name":"Technology"}
```

Campos obligatorios: `name`.

Response:

```json
{"data":{"id":1,"name":"Technology"},"date":"2026-08-24T08:00:00-05:00"}
```

Request workday:

```json
{"start_hour":"08:00","end_hour":"17:00","work_days":"MON,TUE,WED,THU,FRI"}
```

Campos obligatorios: `start_hour`, `end_hour`, `work_days`.

`work_days` debe contener los dias laborales configurados para la jornada. Se recomienda usar codigos separados por coma: `MON`, `TUE`, `WED`, `THU`, `FRI`, `SAT`, `SUN`.

Response:

```json
{"data":{"id":1,"start_hour":"08:00:00","end_hour":"17:00:00","work_days":"MON,TUE,WED,THU,FRI"},"date":"2026-08-24T08:00:00-05:00"}
```

## 4. Modulo Employees

Gestiona usuarios de negocio y empleados.

### Resumen

| Metodo | Ruta | Descripcion |
|---|---|---|
| GET | `/api/users` | Lista usuarios |
| GET | `/api/users/{document}` | Consulta un usuario |
| POST | `/api/users` | Crea un usuario |
| PUT | `/api/users/{document}` | Actualiza un usuario |
| DELETE | `/api/users/{document}` | Elimina un usuario |
| GET | `/api/employees` | Lista empleados |
| GET | `/api/employees/{id}` | Consulta un empleado |
| POST | `/api/employees` | Crea un empleado |
| PUT | `/api/employees/{id}` | Actualiza un empleado |
| DELETE | `/api/employees/{id}` | Elimina un empleado |

### Ejemplos

Request user:

```json
{
  "document": 1001,
  "first_name": "Mauro",
  "last_name": "Perez",
  "phone": 300123456,
  "email": "mauro@example.com",
  "address": "Bogota",
  "id_document_type": 1,
  "id_role": 1
}
```

Todos los campos son obligatorios.

Response:

```json
{"data":{"document":1001,"first_name":"Mauro","last_name":"Perez","phone":300123456,"email":"mauro@example.com","address":"Bogota","id_document_type":1,"id_role":1},"date":"2026-08-24T08:00:00-05:00"}
```

Request employee:

```json
{"id_user":1001,"id_area":1,"id_workday":1}
```

Campos obligatorios: `id_user`, `id_area`, `id_workday`.

Response:

```json
{"data":{"id":1,"id_user":1001,"id_area":1,"id_workday":1},"date":"2026-08-24T08:00:00-05:00"}
```

## 5. Modulo Auth

Gestiona login, logout, validacion de token y sesiones de usuario.

### Resumen

| Metodo | Ruta | Descripcion |
|---|---|---|
| POST | `/api/auth/login` | Autentica credenciales y emite JWT |
| POST | `/api/auth/logout` | Invalida el token actual |
| GET | `/api/auth/validate-token` | Valida el token actual |
| GET | `/api/auth/sessions` | Lista sesiones |
| GET | `/api/auth/sessions/{id}` | Consulta una sesion |
| POST | `/api/auth/sessions` | Crea credenciales de sesion |
| PUT | `/api/auth/sessions/{id}` | Actualiza credenciales de sesion |
| DELETE | `/api/auth/sessions/{id}` | Elimina credenciales de sesion |

### Ejemplos

Request login:

```json
{"username":"mauro","password":"Password123"}
```

Campos obligatorios: `username`, `password`.

Response:

```json
{"data":{"token":"<jwt>","token_type":"Bearer","expires_in_minutes":120},"date":"2026-08-24T08:00:00-05:00"}
```

Request session:

```json
{"username":"mauro","password":"Password123","id_user":1001,"active":false}
```

Campos obligatorios: `username`, `password`, `id_user`. `active` es opcional.

Response:

```json
{"data":{"id":1,"username":"mauro","id_user":1001,"active":false,"expires_at":null},"date":"2026-08-24T08:00:00-05:00"}
```
