-- ================================================================
-- Modelo fisico (referencia) - Clinica San Gabriel
-- Nota: el proyecto usa Code-First (Hibernate ddl-auto=update) y crea
-- estas tablas automaticamente. Este script es solo documentacion / respaldo.
-- ================================================================

CREATE TABLE IF NOT EXISTS area (
    id           BIGSERIAL PRIMARY KEY,
    nombre       VARCHAR(100) NOT NULL UNIQUE,
    descripcion  VARCHAR(250)
);

CREATE TABLE IF NOT EXISTS equipo (
    id                             BIGSERIAL PRIMARY KEY,
    codigo                         VARCHAR(50)  NOT NULL UNIQUE,
    nombre                         VARCHAR(150) NOT NULL,
    marca                          VARCHAR(100),
    modelo                         VARCHAR(100),
    numero_serie                   VARCHAR(100),
    estado                         VARCHAR(30)  NOT NULL,
    frecuencia_mantenimiento_dias  INTEGER,
    fecha_proximo_mantenimiento    DATE,
    area_id                        BIGINT NOT NULL REFERENCES area(id)
);

CREATE TABLE IF NOT EXISTS tecnico (
    id           BIGSERIAL PRIMARY KEY,
    nombre       VARCHAR(150) NOT NULL,
    especialidad VARCHAR(100),
    disponible   BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS solicitud_mantenimiento (
    id                    BIGSERIAL PRIMARY KEY,
    codigo                VARCHAR(50) NOT NULL UNIQUE,
    equipo_id             BIGINT NOT NULL REFERENCES equipo(id),
    area_solicitante_id   BIGINT NOT NULL REFERENCES area(id),
    tipo                  VARCHAR(20) NOT NULL,
    prioridad             VARCHAR(20) NOT NULL,
    observaciones         VARCHAR(500),
    estado                VARCHAR(20) NOT NULL,
    fecha_solicitud       TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS orden_mantenimiento (
    id                       BIGSERIAL PRIMARY KEY,
    solicitud_id             BIGINT NOT NULL UNIQUE REFERENCES solicitud_mantenimiento(id),
    tecnico_id               BIGINT NOT NULL REFERENCES tecnico(id),
    diagnostico              VARCHAR(500),
    actividades              VARCHAR(1000),
    tiempo_empleado_minutos  INTEGER,
    estado_final_equipo      VARCHAR(30),
    fecha_inicio             TIMESTAMP,
    fecha_fin                TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_equipo_area   ON equipo(area_id);
CREATE INDEX IF NOT EXISTS idx_equipo_estado ON equipo(estado);
CREATE INDEX IF NOT EXISTS idx_sol_equipo    ON solicitud_mantenimiento(equipo_id);
