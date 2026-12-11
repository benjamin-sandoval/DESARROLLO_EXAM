-- =====================================================================
-- Script de Base de Datos - Sistema de Gestion de Pedidos Doggie Walker
-- Motor: MySQL 8+ | Normalizacion: Tercera Forma Normal (3FN)
-- =====================================================================

CREATE DATABASE IF NOT EXISTS doggie_walker_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE doggie_walker_db;

-- 1. Tabla Usuario (Inicio de sesion con dos roles)
CREATE TABLE IF NOT EXISTS usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(100) NOT NULL,
    rol ENUM('ADMINISTRADOR', 'TRABAJADOR') NOT NULL
);

-- 2. Tabla Cliente (C4: ID formato CLI-0001)
CREATE TABLE IF NOT EXISTS cliente (
    id VARCHAR(8) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    telefono CHAR(9) NOT NULL,
    direccion VARCHAR(150) NOT NULL,
    tipo_vivienda ENUM('Casa', 'Parcela') NOT NULL
);

-- 3. Tabla Pedido (C1, C5 UNIQUE en codigo_pedido, C6 secuencia de estados)
CREATE TABLE IF NOT EXISTS pedido (
    id VARCHAR(8) PRIMARY KEY,
    codigo_pedido VARCHAR(8) NOT NULL UNIQUE,
    tipo_pedido ENUM('DOMICILIO', 'LOCAL') NOT NULL,
    fecha DATE NOT NULL,
    estado ENUM('Pendiente', 'Listo', 'Entregado', 'Pagado') NOT NULL DEFAULT 'Pendiente',
    cliente_id VARCHAR(8) NOT NULL,
    producto VARCHAR(80) NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10, 2) NOT NULL,
    metodo_pago ENUM('Efectivo', 'Tarjeta') NOT NULL,
    agregado VARCHAR(50) NULL,
    cantidad_agregados INT NOT NULL DEFAULT 0,
    -- Atributos propios de PedidoDomicilio
    zona VARCHAR(50) NULL,
    distancia_km INT NULL,
    hora_pedido TIME NULL,
    -- Atributos propios de PedidoLocal
    atendido_por VARCHAR(30) NULL,
    hora_venta TIME NULL,
    numero_retiro INT NULL,
    CONSTRAINT fk_pedido_cliente FOREIGN KEY (cliente_id)
        REFERENCES cliente(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- Datos iniciales obligatorios de usuarios (uno por rol)
INSERT INTO usuario (nombre_usuario, contrasena, rol) VALUES
('admin', 'admin123', 'ADMINISTRADOR'),
('trabajador', 'trab123', 'TRABAJADOR')
ON DUPLICATE KEY UPDATE rol = VALUES(rol);
