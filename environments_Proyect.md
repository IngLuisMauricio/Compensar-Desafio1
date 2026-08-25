# Environments del Proyecto

Este archivo contiene las llave valor que se deben ajustar en los correspondientes .env y .environment del proyecto, con el objetivo que se pueda desplegar con éxito y así poder hacer uso del software.

## Deployment

1. Carpeta del backend:
```text
JWT_SECRET=wuabucPMbqbad32LqtkO3qd6GQdlx8RucDwSugdoLMXfkbW45ga3lOJHydxBMRvW9zelBuO3zRMjhE7q9xMRWw
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=vc9NS7Vmw0ogjR99KcXfWX2KujDtYZBF
SERVER_PORT=8080
JWT_EXPIRATION_MINUTES=120
SPRING_DATASOURCE_URL=jdbc:postgresql://database:5432/users_db
```

2.  Carpeta de database:
```text
APP_DATABASE_NAME=users_db
POSTGRES_USER=root
POSTGRES_DB=postgres
APP_DATABASE_OWNER=root
POSTGRES_PASSWORD=vc9NS7Vmw0ogjR99KcXfWX2KujDtYZBF
DEFAULT_WORKDAY_START_HOUR=08:00
DEFAULT_WORKDAY_END_HOUR=17:00
DEFAULT_WORKDAY_DAYS=MON,TUE,WED,THU,FRI

APP_ADMIN_USERNAME=admin
APP_ADMIN_PASSWORD_HASH='$2a$10$x76epPJd4.UKCSUQLRiZrO7LOv0QaVV8N2OqHAh9n2Cyx/oyt1Bh2'
APP_ADMIN_DOCUMENT=999999999
APP_ADMIN_FIRST_NAME=Admin
APP_ADMIN_LAST_NAME=Compensar
APP_ADMIN_PHONE=300000000
APP_ADMIN_EMAIL=admin@compensar.local
APP_ADMIN_ADDRESS=Compensar
```

3. Carpeta frontend:
.env:
```text
FRONTEND_HTTP_PORT=4200
BACKEND_PROXY_URL=http://backend:8080
```
---

## Frontend

1. environment.development.ts y environment.ts:
```text
export const environment = {
  production: false,
  userManagerApiUrl: '/api'
};
```