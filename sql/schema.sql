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
('FUT-BSQ013', 'FUTBOL_11', 'El Bosque CD', 15, 'Verde y Blanco', 'Masculino', 'Nómina Validada', 47000, '65.111.222-3', 'Juvenil', 'Césped sintético'),
('FUT-BTN008', 'FUTBOL_11', 'Betania CD', 21, 'Verde y Blanco', 'Masculino', 'Nómina Validada', 37000, '65.111.222-3', 'Juvenil', 'Césped natural'),
('FUT-CAZ009', 'FUTBOL_11', 'Cruz Azul CD', 19, 'Azul y Blanco', 'Masculino', 'Nómina Validada', 37000, '65.111.222-3', 'Juvenil', 'Césped natural'),
('FUT-CCH005', 'FUTBOL_11', 'Cristal Chile CD', 16, 'Celeste y Blanco', 'Masculino', 'Inscrito', 37000, '65.111.222-3', 'Juvenil', 'Césped natural'),
('FUT-CCP011', 'FUTBOL_11', 'Chena Coop', 15, 'Negro y Rojo', 'Masculino', 'Inscrito', 37000, '65.111.222-3', 'Juvenil', 'Césped natural'),
('FUT-CVR003', 'FUTBOL_11', 'Julio Covarrubias CD', 20, 'Blanco y Azul', 'Masculino', 'Habilitado para Jugar', 47000, '65.111.222-3', 'Juvenil', 'Césped sintético'),
('FUT-HUR001', 'FUTBOL_11', 'Huracán del Centro', 18, 'Azul y Blanco', 'Masculino', 'Habilitado para Jugar', 55000, '65.111.222-3', 'Adulto', 'Césped sintético'),
('FUT-ITC010', 'FUTBOL_11', 'Intercampesino', 14, 'Celeste y Blanco', 'Masculino', 'Habilitado para Jugar', 47000, '65.111.222-3', 'Juvenil', 'Césped sintético'),
('FUT-MRC004', 'FUTBOL_11', 'Marruecos CD', 16, 'Rojo y Negro', 'Masculino', 'Nómina Validada', 37000, '65.111.222-3', 'Juvenil', 'Césped natural'),
('FUT-QTH014', 'FUTBOL_11', 'Queltehue CD', 17, 'Blanco y Naranja', 'Masculino', 'Inscrito', 45000, '65.111.222-3', 'Adulto', 'Césped natural'),
('FUT-RPH012', 'FUTBOL_11', 'Real Padre Hurtado', 19, 'Azul y Blanco', 'Masculino', 'Inscrito', 47000, '65.111.222-3', 'Juvenil', 'Césped sintético'),
('FUT-SAT006', 'FUTBOL_11', 'San Alberto CD', 18, 'Azul y Blanco', 'Masculino', 'Inscrito', 37000, '65.111.222-3', 'Juvenil', 'Césped natural'),
('FUT-SRS007', 'FUTBOL_11', 'Santa Rosa CD', 15, 'Azul', 'Masculino', 'Inscrito', 37000, '65.111.222-3', 'Juvenil', 'Césped natural');

INSERT INTO equipo_futbol (codigo, tipo_equipo, nombre, cantidad_jugadores, color_camiseta, rama, estado, costo_inscripcion, rut_club, horario_preferente, partidos_previos) VALUES
('FUT-SRO002', 'FUTBOLITO', 'Leonas de Santa Rosa', 11, 'Rojo', 'Femenino', 'Nómina Validada', 35000, '65.333.444-5', 'Nocturno', 6);

INSERT INTO equipo_futbol (codigo, tipo_equipo, nombre, cantidad_jugadores, color_camiseta, rama, estado, costo_inscripcion, rut_club, nivel_competitivo, requiere_petos) VALUES
    ('FUT-SLS015', 'FUTSAL', 'San Luis CD', 12, 'Amarillo y Negro', 'Mixto', 'Inscrito', 22000, '65.333.444-5', 'Recreativo', 0);