# Deployment

## Estructura

La raiz `deployment` contiene este README y las capas:

- `database`
- `backend`
- `frontend`

Cada capa se ejecuta desde su propia carpeta con:

```bash
docker compose up -d --build
```

## Variables por capa

### Database

Archivo local requerido: `deployment/database/.env`

Plantilla versionada: `deployment/database/.env.example`

Variables requeridas en el archivo local:

- `POSTGRES_USER`
- `POSTGRES_PASSWORD`
- `POSTGRES_DB`
- `APP_DATABASE_NAME`
- `APP_DATABASE_OWNER`

`POSTGRES_DB` corresponde a la base de arranque del contenedor. `APP_DATABASE_NAME` corresponde a la base de datos de la aplicacion que crean los scripts.

Scripts de inicializacion:

  - `deployment/database/user_manager_db/00_create_db.sql`
  - `deployment/database/user_manager_db/01_create_schema.sql`

### Backend

Archivo local requerido: `deployment/backend/.env`

Plantilla versionada: `deployment/backend/.env.example`

Variables requeridas en el archivo local:

- `SERVER_PORT`
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `JWT_SECRET`
- `JWT_EXPIRATION_MINUTES`

### Frontend

Archivo local requerido: `deployment/frontend/.env`

Plantilla versionada: `deployment/frontend/.env.example`

Variables requeridas en el archivo local:

- `FRONTEND_HTTP_PORT`
- `BACKEND_PROXY_URL`

`BACKEND_PROXY_URL` debe apuntar al origen del backend. No debe incluir el prefijo `/api`, porque Nginx conserva la ruta original de cada peticion.

## Ejecucion

Desde la raiz del repositorio:

```bash
cd deployment/database
docker compose up -d --build

cd ../backend
docker compose up -d --build

cd ../frontend
docker compose up -d --build
```

La exposicion publica y el proxy interno se definen con las variables de cada `.env`.

## URLs locales

Con la configuracion local por defecto, las URLs que se pueden copiar y pegar en el navegador son:

- Frontend: `http://localhost:4200/login`
- Swagger del backend: `http://localhost:4200/swagger-ui/index.html`
- OpenAPI del backend: `http://localhost:4200/v3/api-docs`

El frontend expone estas rutas mediante Nginx. El backend y la base de datos no se exponen directamente al navegador.

## Admin generico

Despues de levantar la DB, crear el usuario admin con un hash BCrypt:

```powershell
$env:ADMIN_PASSWORD_HASH = "<bcrypt_hash>"
.\deployment\database\scripts\create_admin_user.ps1
```

No se debe versionar el password ni el hash real.

## Apagado

```bash
cd deployment/frontend
docker compose down

cd ../backend
docker compose down

cd ../database
docker compose down
```
