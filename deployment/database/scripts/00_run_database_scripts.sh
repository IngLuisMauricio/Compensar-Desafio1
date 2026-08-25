#!/bin/sh
set -eu

psql -v ON_ERROR_STOP=1 \
  --username "$POSTGRES_USER" \
  --dbname "$POSTGRES_DB" \
  -v app_database_name="$APP_DATABASE_NAME" \
  -v app_database_owner="$APP_DATABASE_OWNER" \
  -f /database-scripts/00_create_db.sql

psql -v ON_ERROR_STOP=1 \
  --username "$POSTGRES_USER" \
  --dbname "$POSTGRES_DB" \
  -v app_database_name="$APP_DATABASE_NAME" \
  -v app_database_owner="$APP_DATABASE_OWNER" \
  -f /database-scripts/01_create_schema.sql

psql -v ON_ERROR_STOP=1 \
  --username "$POSTGRES_USER" \
  --dbname "$APP_DATABASE_NAME" \
  -v admin_username="$APP_ADMIN_USERNAME" \
  -v admin_password_hash="$APP_ADMIN_PASSWORD_HASH" \
  -v admin_document="$APP_ADMIN_DOCUMENT" \
  -v admin_first_name="$APP_ADMIN_FIRST_NAME" \
  -v admin_last_name="$APP_ADMIN_LAST_NAME" \
  -v admin_phone="$APP_ADMIN_PHONE" \
  -v admin_email="$APP_ADMIN_EMAIL" \
  -v admin_address="$APP_ADMIN_ADDRESS" \
  -f /database-scripts/02_create_admin_user.sql
