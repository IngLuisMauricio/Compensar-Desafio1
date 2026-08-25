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
