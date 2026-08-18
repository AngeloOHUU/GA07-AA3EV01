-- =============================================================
-- Core OHUU HSEQ - Modulo CU-01: Gestion de Usuarios
-- Script de creacion de la base de datos MySQL
-- Motor: MySQL 8.0+
-- Convenciones: snake_case para tablas y columnas,
--               Tercera Forma Normal (3FN) segun Documento Maestro
-- =============================================================

-- Creacion de la base de datos del sistema
CREATE DATABASE IF NOT EXISTS ohuu_hseq_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE ohuu_hseq_db;

-- -------------------------------------------------------------
-- Tabla: usuario
-- Descripcion: Actores humanos del sistema SG-SST.
-- Campos requeridos: id autoincremental, nombre, celular, correo.
-- Se adicionan estado_activo (borrado logico, politica 6.2)
-- y fecha_registro (trazabilidad de auditoria).
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS usuario (
    id_usuario     INT          NOT NULL AUTO_INCREMENT COMMENT 'Identificador unico del usuario (PK)',
    nombre         VARCHAR(100) NOT NULL                COMMENT 'Nombre completo del usuario',
    celular        VARCHAR(15)  NOT NULL                COMMENT 'Numero de celular de contacto',
    correo         VARCHAR(120) NOT NULL                COMMENT 'Correo electronico (unico por usuario)',
    estado_activo  TINYINT(1)   NOT NULL DEFAULT 1      COMMENT '1 = activo, 0 = inactivo (borrado logico)',
    fecha_registro DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha y hora de registro',
    CONSTRAINT pk_usuario PRIMARY KEY (id_usuario),
    CONSTRAINT uk_usuario_correo UNIQUE (correo)
) ENGINE = InnoDB
  COMMENT = 'Usuarios del sistema - Modulo CU-01 Gestion de Usuarios';

-- -------------------------------------------------------------
-- Datos de prueba (semilla)
-- -------------------------------------------------------------
INSERT INTO usuario (nombre, celular, correo) VALUES
    ('Carlos Perez',    '3001234567', 'carlos.perez@ohuu.com'),
    ('Maria Gonzalez',  '3109876543', 'maria.gonzalez@ohuu.com'),
    ('Andres Ramirez',  '3205556677', 'andres.ramirez@ohuu.com');

-- Consulta de verificacion
SELECT * FROM usuario;
