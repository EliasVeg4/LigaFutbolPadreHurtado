CREATE DATABASE IF NOT EXISTS lcfph_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE lcfph_db;

CREATE TABLE club_deportivo (
    rut VARCHAR(12) PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL,
    sector ENUM('Centro', 'Santa Rosa de Chena', 'El Trebal', 'Los Silos', 'La Laguna') NOT NULL,
    telefono VARCHAR(9) NOT NULL
);

CREATE TABLE equipo_futbol (
    codigo VARCHAR(10) PRIMARY KEY,
    tipo_equipo ENUM('FUTBOL_11', 'FUTBOLITO', 'FUTSAL') NOT NULL,
    nombre VARCHAR(40) NOT NULL,
    cantidad_jugadores INT NOT NULL,
    color_camiseta VARCHAR(20) NOT NULL,
    rama ENUM('Masculino', 'Femenino', 'Mixto') NOT NULL,
    estado ENUM('Inscrito', 'Nómina Validada', 'Habilitado para Jugar', 'Participación Finalizada') NOT NULL DEFAULT 'Inscrito',
    costo_inscripcion INT NOT NULL,
    rut_club VARCHAR(12) NOT NULL,

    categoria ENUM('Juvenil', 'Adulto', 'Senior') NULL,
    tipo_cancha ENUM('Césped natural', 'Césped sintético', 'Tierra') NULL,

    horario_preferente ENUM('Diurno', 'Vespertino', 'Nocturno') NULL,
    partidos_previos INT NULL,

    nivel_competitivo ENUM('Recreativo', 'Competitivo') NULL,
    requiere_petos BOOLEAN NULL,

    CONSTRAINT fk_equipo_club FOREIGN KEY (rut_club) REFERENCES club_deportivo(rut)
        ON UPDATE CASCADE ON DELETE RESTRICT
);

INSERT INTO club_deportivo (rut, nombre, sector, telefono) VALUES
('65.111.222-3', 'Club Deportivo Unión Padre Hurtado', 'Centro', '987654321'),
('65.333.444-5', 'Junta de Vecinos Santa Rosa', 'Santa Rosa de Chena', '912345678');

INSERT INTO equipo_futbol (codigo, tipo_equipo, nombre, cantidad_jugadores, color_camiseta, rama, estado, costo_inscripcion, rut_club, categoria, tipo_cancha) VALUES
('FUT-HUR001', 'FUTBOL_11', 'Huracán del Centro', 18, 'Azul y Blanco', 'Masculino', 'Inscrito', 55000, '65.111.222-3', 'Adulto', 'Césped sintético'),
('FUT-CVR003', 'FUTBOL_11', 'Julio Covarrubias FC', 20, 'Blanco y Azul', 'Masculino', 'Inscrito', 47000, '65.111.222-3', 'Juvenil', 'Césped sintético');
INSERT INTO equipo_futbol (codigo, tipo_equipo, nombre, cantidad_jugadores, color_camiseta, rama, estado, costo_inscripcion, rut_club, horario_preferente, partidos_previos) VALUES
('FUT-SRO002', 'FUTBOLITO', 'Leonas de Santa Rosa', 11, 'Rojo', 'Femenino', 'Nómina Validada', 35000, '65.333.444-5', 'Nocturno', 6);
