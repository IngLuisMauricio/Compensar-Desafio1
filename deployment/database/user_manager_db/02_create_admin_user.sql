\connect users_db;

WITH document_type_seed AS (
    INSERT INTO document_type(name)
    VALUES ('CC')
    ON CONFLICT (name) DO UPDATE SET name = EXCLUDED.name
    RETURNING id
),
role_seed AS (
    INSERT INTO rol(name)
    VALUES ('Administrador')
    ON CONFLICT (name) DO UPDATE SET name = EXCLUDED.name
    RETURNING id
),
admin_user_seed AS (
    INSERT INTO app_user(
        document,
        first_name,
        last_name,
        phone,
        email,
        address,
        id_document_type,
        id_role
    )
    SELECT
        999999999,
        'Admin',
        'Compensar',
        300000000,
        'admin@compensar.local',
        'Compensar',
        document_type_seed.id,
        role_seed.id
    FROM document_type_seed, role_seed
    ON CONFLICT (document) DO UPDATE SET
        first_name = EXCLUDED.first_name,
        last_name = EXCLUDED.last_name,
        phone = EXCLUDED.phone,
        email = EXCLUDED.email,
        address = EXCLUDED.address,
        id_document_type = EXCLUDED.id_document_type,
        id_role = EXCLUDED.id_role
    RETURNING document
)
INSERT INTO user_session(username, password_hash, id_user, active)
SELECT
    'admin',
    '$2b$10$0Kn0Cnkdzr.Hk/L6SxVWYOJoeWCyPjUmaXV/.BEjywXrqwwcrEPC2',
    admin_user_seed.document,
    FALSE
FROM admin_user_seed
ON CONFLICT (username) DO UPDATE SET
    password_hash = EXCLUDED.password_hash,
    id_user = EXCLUDED.id_user,
    active = FALSE,
    token = NULL,
    expires_at = NULL;
