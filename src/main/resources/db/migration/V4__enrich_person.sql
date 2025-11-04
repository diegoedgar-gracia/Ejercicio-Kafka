-- ==============================================
-- V2__alter_users_add_columns_and_seed.sql
-- Añadir columnas: age, country, dni
-- Sembrar datos iniciales
-- ==============================================

-- 1️⃣ Agregar nuevas columnas a la tabla existente
ALTER TABLE users
    ADD COLUMN age INT NOT NULL DEFAULT 0,
  ADD COLUMN country VARCHAR(2) NOT NULL DEFAULT 'ES',
  ADD COLUMN dni VARCHAR(32) NOT NULL DEFAULT '';

CREATE INDEX idx_users_dni ON users(dni);

-- 3️⃣ Actualizar registros existentes con valores válidos
UPDATE users
SET age = CASE name
              WHEN 'Ana' THEN 28
              WHEN 'Luis' THEN 35
              WHEN 'María' THEN 42
              ELSE 25
    END,
    country = CASE name
                  WHEN 'Ana' THEN 'ES'
                  WHEN 'Luis' THEN 'MX'
                  WHEN 'María' THEN 'AR'
                  ELSE 'ES'
        END,
    dni = CASE name
              WHEN 'Ana' THEN 'DNI001A'
              WHEN 'Luis' THEN 'DNI002L'
              WHEN 'María' THEN 'DNI003M'
              ELSE CONCAT('DNI', LPAD(id::text, 4, '0'))
        END;

-- 4️⃣ Insertar más datos de ejemplo
INSERT INTO users (name, age, country, dni) VALUES
                                                ('Carlos', 30, 'CL', 'DNI004C'),
                                                ('Sofía', 25, 'PE', 'DNI005S'),
                                                ('Jorge', 33, 'CO', 'DNI006J');
