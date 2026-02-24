CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE TABLE employees (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    full_name VARCHAR(150) NOT NULL,
    cpf VARCHAR(11) NOT NULL UNIQUE,
    email VARCHAR(150) NOT NULL UNIQUE,
    birth_date DATE,
    admission_date DATE NOT NULL,
    department VARCHAR(80),
    job_title VARCHAR(80),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);
CREATE INDEX idx_employees_full_name ON employees (full_name);
CREATE INDEX idx_employees_department ON employees (department);