DROP DATABASE IF EXISTS granja_db;
CREATE DATABASE granja_db;
USE granja_db;

-- Tabla de granjas
CREATE TABLE IF NOT EXISTS granjas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    ubicacion VARCHAR(150) NOT NULL,
    propietario VARCHAR(100) NOT NULL
);

-- Tabla de corrales
CREATE TABLE IF NOT EXISTS corrales (
    id INT AUTO_INCREMENT PRIMARY KEY,
    granja_id INT NOT NULL,
    nombre VARCHAR(50) NOT NULL,
    capacidad INT NOT NULL,
    FOREIGN KEY (granja_id) REFERENCES granjas(id) ON DELETE CASCADE
);

-- Tabla de animales
CREATE TABLE IF NOT EXISTS animales (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero_crotal VARCHAR(20) NOT NULL UNIQUE,
    especie VARCHAR(50) NOT NULL,
    raza VARCHAR(50) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    peso_kg DECIMAL(6,2) NOT NULL,
    estado_salud VARCHAR(50) DEFAULT 'Sano',
    proposito VARCHAR(50) NOT NULL,
    corral_id INT,
    FOREIGN KEY (corral_id) REFERENCES corrales(id) ON DELETE SET NULL
);

-- Tabla de tratamientos médicos
CREATE TABLE IF NOT EXISTS tratamientos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    animal_id INT NOT NULL,
    descripcion VARCHAR(200) NOT NULL,
    fecha DATE NOT NULL,
    FOREIGN KEY (animal_id) REFERENCES animales(id) ON DELETE CASCADE
);

-- Inserción de datos de ejemplo
INSERT INTO granjas (nombre, ubicacion, propietario) VALUES ('Granja Los Pinos', 'Norte', 'Carlos Pérez');
INSERT INTO granjas (nombre, ubicacion, propietario) VALUES ('Granja El Valle', 'Sur', 'María Gómez');

INSERT INTO corrales (granja_id, nombre, capacidad) VALUES (1, 'Corral Norte', 10);
INSERT INTO corrales (granja_id, nombre, capacidad) VALUES (1, 'Corral Sur', 15);
INSERT INTO corrales (granja_id, nombre, capacidad) VALUES (2, 'Establo Principal', 5);

INSERT INTO animales (numero_crotal, especie, raza, fecha_nacimiento, peso_kg, estado_salud, proposito, corral_id) VALUES 
('ES123456789', 'Bovino', 'Frisona', '2020-04-12', 650.50, 'Sano', 'Leche', 1),
('ES987654321', 'Bovino', 'Angus', '2024-03-16', 420.00, 'Sano', 'Carne', 1),
('ES456123789', 'Porcino', 'Duroc', '2023-06-19', 110.20, 'Enfermo', 'Carne', 3);

INSERT INTO tratamientos (animal_id, descripcion, fecha) VALUES 
(3, 'Administración de antibióticos por infección leve', '2023-10-15');
