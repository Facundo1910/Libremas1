-- Script para configurar la base de datos PostgreSQL para LibreMas
-- Ejecutar como usuario postgres

-- Crear base de datos
CREATE DATABASE libremas_db;

-- Crear usuario
CREATE USER libremas_user WITH PASSWORD 'libremas_password';

-- Otorgar permisos
GRANT ALL PRIVILEGES ON DATABASE libremas_db TO libremas_user;

-- Conectar a la base de datos
\c libremas_db;

-- Otorgar permisos en el esquema público
GRANT ALL ON SCHEMA public TO libremas_user;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO libremas_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO libremas_user;

-- Configurar permisos por defecto para futuras tablas
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO libremas_user;
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO libremas_user;

-- Verificar la configuración
\du
\l
