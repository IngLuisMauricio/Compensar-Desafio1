DROP DATABASE IF EXISTS :"app_database_name" WITH (FORCE);
CREATE DATABASE :"app_database_name"
    WITH
    OWNER = :"app_database_owner"
    ENCODING = 'UTF8'
    LC_COLLATE = 'en_US.utf8'
    LC_CTYPE   = 'en_US.utf8'
    TEMPLATE = template0;
