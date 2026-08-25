# Deployment

## Arquitectura de contenedores

El despliegue usa tres contenedores:

- `Compensar-Desafio1-db`: PostgreSQL. No publica puertos externos y solo vive en `compensar-desafio1_internal_db_net`.
- `Compensar-Desafio1-back`: backend Spring Boot. No publica puertos externos; expone `8080` solo para la red Docker.
- `Compensar-Desafio1-front`: frontend Angular servido por Nginx. Publica `4200:80` y expone la API por `/api` usando proxy Nginx hacia `backend:8080`.

## Redes

- `compensar-desafio1_internal_db_net`: red interna. La usan DB y backend. No debe ser conocida por frontend ni servicios externos.
- `compensar-desafio1_frontend_net`: red de frontend/backend. La usan frontend y backend para que Nginx pueda enrutar `/api`.

## Variables requeridas

Crear archivos `.env` locales a partir de los ejemplos de cada capa y definir valores reales fuera del repositorio:

```bash
POSTGRES_USER=
POSTGRES_PASSWORD=
SPRING_DATASOURCE_USERNAME=
SPRING_DATASOURCE_PASSWORD=
JWT_SECRET=
```

El nombre de la base de datos no se debe cambiar: `users_db`.

La URL interna del backend queda fija sobre ese nombre:

```bash
jdbc:postgresql://database:5432/users_db
```

## Ejecucion completa

Este proyecto no mantiene archivos ejecutables en la raiz de `deployment`; la ejecucion se realiza por capa desde la raiz del repositorio:

```bash
docker compose --env-file deployment/database/.env -f deployment/database/docker-compose.yml up -d --build
docker compose --env-file deployment/backend/.env -f deployment/backend/docker-compose.yml up -d --build
docker compose -f deployment/frontend/docker-compose.yml up -d --build
```

Servicios expuestos:

- Frontend: `http://localhost:4200`
- API por gateway frontend: `http://localhost:4200/api`

La DB y el backend no quedan publicados directamente en el host.

## Ejecucion por capas

Desde la raiz del repositorio:

```bash
docker compose --env-file deployment/database/.env -f deployment/database/docker-compose.yml up -d --build
docker compose --env-file deployment/backend/.env -f deployment/backend/docker-compose.yml up -d --build
docker compose -f deployment/frontend/docker-compose.yml up -d --build
```

Orden requerido:

1. `database`: crea la DB, el schema y la red interna.
2. `backend`: se conecta a la DB por `internal_db_net` y crea `frontend_net`.
3. `frontend`: publica la web y proxy `/api` hacia el backend.

## Admin generico

Despues de levantar la DB, crear el usuario admin con un hash BCrypt provisto por variable o parametro:

```powershell
$env:ADMIN_PASSWORD_HASH = "<bcrypt_hash>"
.\deployment\database\scripts\create_admin_user.ps1
```

No se debe versionar el password ni el hash real.

## Apagado

Por capas:

```bash
docker compose -f deployment/frontend/docker-compose.yml down
docker compose --env-file deployment/backend/.env -f deployment/backend/docker-compose.yml down
docker compose --env-file deployment/database/.env -f deployment/database/docker-compose.yml down
```
