DROP DATABASE IF EXISTS users_db WITH (FORCE);
CREATE DATABASE users_db
    WITH
    OWNER = root
    ENCODING = 'UTF8'
    LC_COLLATE = 'en_US.utf8'
    LC_CTYPE   = 'en_US.utf8'
    TEMPLATE = template0;