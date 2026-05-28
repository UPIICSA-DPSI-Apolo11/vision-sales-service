-- ======================================================
-- SIGCAO + LIMBO + Asesor de Ventas
-- Ejecutar en MySQL (Workbench / CLI) sobre la BD SIGCAO
-- Orden: de arriba hacia abajo
-- ======================================================

USE SIGCAO;

-- ------------------------------------------------------
-- 1) Corregir Fecha_Nacimiento (error al arrancar Spring)
-- ------------------------------------------------------
-- Revisa tipo actual:
-- SELECT COLUMN_NAME, DATA_TYPE, COLUMN_TYPE
-- FROM INFORMATION_SCHEMA.COLUMNS
-- WHERE TABLE_SCHEMA = 'SIGCAO' AND TABLE_NAME = 'Sujeto' AND COLUMN_NAME = 'Fecha_Nacimiento';

-- Solo si Fecha_Nacimiento sigue siendo VARCHAR/texto, ejecuta bloque A y B.
-- Si ya corriste ALTER y quedó en DATE, salta al paso 2 del script.

-- Bloque A (opcional): limpiar vacíos con Safe Updates activo
-- Usa la PK en el WHERE (ID_Sujeto > 0) para que Workbench no bloquee.
/*
UPDATE Sujeto
SET Fecha_Nacimiento = NULL
WHERE ID_Sujeto > 0
  AND (
    Fecha_Nacimiento IS NULL
    OR TRIM(CAST(Fecha_Nacimiento AS CHAR)) = ''
  );
*/

-- Bloque B: convertir columna a DATE
-- ALTER TABLE Sujeto
--   MODIFY COLUMN Fecha_Nacimiento DATE NULL;

-- ------------------------------------------------------
-- 2) Migraciones LIMBO (tablas e índices)
-- ------------------------------------------------------
CREATE TABLE IF NOT EXISTS Historial_Asignaciones (
  ID_Historial INT PRIMARY KEY AUTO_INCREMENT,
  ID_Paciente INT NOT NULL,
  ID_Usuario_Asignado INT,
  Tipo_Asignacion VARCHAR(50) NOT NULL COMMENT 'OPTOMETRISTA|ASESOR|TECNICO|ORDEN_TALLER',
  Estado_Asignacion VARCHAR(20) NOT NULL DEFAULT 'ACTIVA' COMMENT 'ACTIVA|COMPLETADA|CANCELADA',
  Fecha_Asignacion DATETIME NOT NULL,
  Fecha_Finalizacion DATETIME,
  Rol_Usuario VARCHAR(50) COMMENT 'OPTOMETRISTA|ASESOR_VENTAS|TECNICO_TALLER',
  Motivo TEXT,
  Notas TEXT,
  Creado_Por VARCHAR(100),
  Fecha_Creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  Modificado_Por VARCHAR(100),
  Fecha_Modificacion TIMESTAMP NULL,
  KEY idx_id_paciente (ID_Paciente),
  KEY idx_id_usuario_asignado (ID_Usuario_Asignado),
  KEY idx_tipo_asignacion (Tipo_Asignacion),
  KEY idx_estado_asignacion (Estado_Asignacion),
  KEY idx_fecha_asignacion (Fecha_Asignacion),
  KEY idx_rol_usuario (Rol_Usuario)
);

CREATE TABLE IF NOT EXISTS Estado_Usuario (
  ID_Estado_Usuario INT PRIMARY KEY AUTO_INCREMENT,
  ID_Sujeto INT NOT NULL,
  Estado VARCHAR(20) NOT NULL DEFAULT 'DISPONIBLE' COMMENT 'DISPONIBLE|OCUPADO|FUERA',
  Fecha_Actualizacion DATETIME DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uk_estado_usuario_sujeto (ID_Sujeto),
  KEY idx_id_sujeto (ID_Sujeto),
  KEY idx_estado (Estado),
  CONSTRAINT fk_estado_usuario_sujeto FOREIGN KEY (ID_Sujeto) REFERENCES Sujeto(ID_Sujeto)
);

-- Índices extra (OPCIONAL).
-- Tu versión de MySQL no soporta "CREATE INDEX IF NOT EXISTS".
-- La tabla Historial_Asignaciones ya trae índices básicos al crearse.
-- Si quieres estos compuestos y no existen, ejecútalos uno por uno:
-- CREATE INDEX idx_historial_paciente_tipo ON Historial_Asignaciones(ID_Paciente, Tipo_Asignacion);
-- CREATE INDEX idx_historial_usuario_estado ON Historial_Asignaciones(ID_Usuario_Asignado, Estado_Asignacion);
-- CREATE INDEX idx_estado_usuario_estado ON Estado_Usuario(Estado);

-- ------------------------------------------------------
-- 3) Catálogos mínimos
-- ------------------------------------------------------
INSERT IGNORE INTO Cat_Roles (Nombre_Rol, Descripcion, Creado_Por, Fecha_Creacion)
VALUES
  ('OPTOMETRISTA', 'Profesional que realiza exámenes oftalmológicos', 'SYSTEM', NOW()),
  ('ASESOR_VENTAS', 'Asesor que realiza ventas y atención al cliente', 'SYSTEM', NOW()),
  ('TECNICO_TALLER', 'Técnico que fabrica y moldea lentes', 'SYSTEM', NOW());

INSERT IGNORE INTO Cat_Estatus (Nombre, Modulo, Creado_Por, Fecha_Creacion)
VALUES
  ('ACTIVO', 'Sujetos', 'SYSTEM', NOW()),
  ('INACTIVO', 'Sujetos', 'SYSTEM', NOW());

-- ------------------------------------------------------
-- 4) Estado_Usuario para asesores existentes (sin duplicar)
-- ------------------------------------------------------
INSERT INTO Estado_Usuario (ID_Sujeto, Estado, Fecha_Actualizacion)
SELECT s.ID_Sujeto, 'DISPONIBLE', NOW()
FROM Sujeto s
INNER JOIN Perfil_Laboral pl ON pl.ID_Sujeto = s.ID_Sujeto
INNER JOIN Cat_Roles r ON r.ID_Rol = pl.ID_Rol
WHERE r.Nombre_Rol = 'ASESOR_VENTAS'
  AND NOT EXISTS (
    SELECT 1 FROM Estado_Usuario eu WHERE eu.ID_Sujeto = s.ID_Sujeto
  );

-- ------------------------------------------------------
-- 5) Datos de prueba (solo si no tienes asesores)
-- ------------------------------------------------------
-- SELECT COUNT(*) AS total_asesores
-- FROM Perfil_Laboral pl
-- JOIN Cat_Roles r ON r.ID_Rol = pl.ID_Rol
-- WHERE r.Nombre_Rol = 'ASESOR_VENTAS';

-- Si total_asesores = 0, descomenta bloque:
/*
SET @id_estatus_activo := (SELECT ID_Estatus FROM Cat_Estatus WHERE Nombre = 'ACTIVO' LIMIT 1);
SET @id_rol_asesor := (SELECT ID_Rol FROM Cat_Roles WHERE Nombre_Rol = 'ASESOR_VENTAS' LIMIT 1);

INSERT INTO Sujeto (Nombre, Apellido_Paterno, Apellido_Materno, Fecha_Nacimiento, Genero, ID_Estatus, Creado_Por)
VALUES ('Ana', 'Lopez', 'Ruiz', '1990-05-10', 'F', @id_estatus_activo, 'SEED');

SET @id_asesor := LAST_INSERT_ID();

INSERT INTO Perfil_Laboral (ID_Sujeto, Matricula, ID_Rol, Fecha_Ingreso, Creado_Por)
VALUES (@id_asesor, 'ASE-001', @id_rol_asesor, CURDATE(), 'SEED');

INSERT INTO Estado_Usuario (ID_Sujeto, Estado, Fecha_Actualizacion)
VALUES (@id_asesor, 'DISPONIBLE', NOW());
*/

-- ------------------------------------------------------
-- 6) Verificación rápida
-- ------------------------------------------------------
SELECT 'Sujeto.Fecha_Nacimiento' AS check_item, DATA_TYPE
FROM INFORMATION_SCHEMA.COLUMNS
WHERE TABLE_SCHEMA = 'SIGCAO' AND TABLE_NAME = 'Sujeto' AND COLUMN_NAME = 'Fecha_Nacimiento';

SELECT s.ID_Sujeto, s.Nombre, r.Nombre_Rol, eu.Estado
FROM Sujeto s
JOIN Perfil_Laboral pl ON pl.ID_Sujeto = s.ID_Sujeto
JOIN Cat_Roles r ON r.ID_Rol = pl.ID_Rol
LEFT JOIN Estado_Usuario eu ON eu.ID_Sujeto = s.ID_Sujeto
WHERE r.Nombre_Rol = 'ASESOR_VENTAS';

COMMIT;
