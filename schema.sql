-- =====================================================
-- Script de base de datos: Zona Fit (GYM)
-- Motor: MySQL 8.x
-- Autor: Jonathan Jimenez
-- =====================================================

-- 1. Crear la base de datos
CREATE DATABASE IF NOT EXISTS zona_fit_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE zona_fit_db;

-- 2. Crear la tabla cliente
DROP TABLE IF EXISTS cliente;

CREATE TABLE cliente (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(50)  NOT NULL,
    apellido    VARCHAR(50)  NOT NULL,
    membresia   INT          NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. Datos de ejemplo
INSERT INTO cliente (nombre, apellido, membresia) VALUES
    ('Carlos',   'Ramirez',  1500),
    ('Maria',    'Lopez',    2000),
    ('Juan',     'Perez',    1200),
    ('Ana',      'Garcia',   1800),
    ('Luis',     'Martinez', 2500);

-- 4. Verificacion
SELECT * FROM cliente;
