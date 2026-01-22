-- Script para verificar y corregir la estructura de la tabla usuarios
-- Ejecuta estos comandos en MySQL (en la base de datos stand_alone)

-- 1. Ver la estructura actual de la tabla
DESCRIBE usuarios;

-- 2. Ver todas las columnas y sus tipos
SHOW COLUMNS FROM usuarios;

-- 3. Si la tabla tiene columnas incorrectas o adicionales, 
--    puedes recrearla con este comando:
--    (CUIDADO: Esto eliminará todos los datos existentes)

DROP TABLE IF EXISTS usuarios;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(255) NOT NULL,
    contraseña VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

