\connect :app_database_name;

CREATE TABLE area(
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE rol(
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE workday(
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    start_hour TIME NOT NULL,
    end_hour TIME NOT NULL,
    work_days VARCHAR(50) NOT NULL
);

CREATE TABLE document_type(
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE app_user(
    document INTEGER PRIMARY KEY NOT NULL,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    phone INTEGER NOT NULL,
    email VARCHAR(255) NOT NULL,
    address VARCHAR(255) NOT NULL,
    id_document_type INTEGER NOT NULL,
    id_role INTEGER NOT NULL,
    CONSTRAINT fk_app_user_document_type FOREIGN KEY (id_document_type) REFERENCES document_type(id),
    CONSTRAINT fk_app_user_rol FOREIGN KEY (id_role) REFERENCES rol(id)
);

CREATE TABLE user_session(
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    id_user INTEGER NOT NULL,
    token VARCHAR(1024),
    active BOOLEAN NOT NULL DEFAULT FALSE,
    expires_at TIMESTAMPTZ,
    CONSTRAINT fk_user_session_user FOREIGN KEY (id_user) REFERENCES app_user(document)
);

CREATE TABLE employee(
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_user INTEGER NOT NULL,
    id_area INTEGER NOT NULL,
    id_workday INTEGER NOT NULL,
    CONSTRAINT fk_employee_user FOREIGN KEY (id_user) REFERENCES app_user(document),
    CONSTRAINT fk_employee_area FOREIGN KEY (id_area) REFERENCES area(id),
    CONSTRAINT fk_employee_workday FOREIGN KEY (id_workday) REFERENCES workday(id)
);
