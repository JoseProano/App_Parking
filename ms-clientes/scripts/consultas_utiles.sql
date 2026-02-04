-- ============================================
-- CONSULTAS ÚTILES PARA LA BASE DE DATOS
-- Sistema de Gestión de Personas y Vehículos
-- ============================================

-- ============================================
-- 1. CONSULTAS BÁSICAS DE PERSONAS
-- ============================================

-- Buscar persona natural por cédula
SELECT 
    p.id,
    p.identificacion AS cedula,
    p.nombre || ' ' || pn.apellido AS nombre_completo,
    pn.genero,
    pn.fecha_nacimiento,
    pn.estado_civil,
    p.telefono,
    p.email
FROM persona p
INNER JOIN persona_natural pn ON p.id = pn.id
WHERE p.identificacion = '1713175071';

-- Buscar persona jurídica por RUC
SELECT 
    p.id,
    p.identificacion AS ruc,
    pj.razon_social,
    pj.actividad_economica,
    pj.representante_legal,
    pj.fecha_constitucion,
    p.telefono,
    p.email
FROM persona p
INNER JOIN persona_juridica pj ON p.id = pj.id
WHERE p.identificacion = '1713175071001';

-- Buscar personas por email
SELECT 
    p.id,
    p.identificacion,
    p.nombre,
    p.email,
    CASE 
        WHEN pn.id IS NOT NULL THEN 'Natural'
        WHEN pj.id IS NOT NULL THEN 'Jurídica'
    END AS tipo_persona
FROM persona p
LEFT JOIN persona_natural pn ON p.id = pn.id
LEFT JOIN persona_juridica pj ON p.id = pj.id
WHERE p.email LIKE '%example.com';

-- Listar personas activas
SELECT 
    p.identificacion,
    p.nombre,
    p.telefono,
    p.email,
    p.activo
FROM persona p
WHERE p.activo = true
ORDER BY p.nombre;


-- ============================================
-- 2. CONSULTAS DE VEHÍCULOS
-- ============================================

-- Buscar vehículo por placa
SELECT 
    v.placa,
    v.marca,
    v.modelo,
    v.anio_fabricacion,
    v.color,
    v.cilindrada,
    CASE 
        WHEN m.id IS NOT NULL THEN 'Moto - ' || m.tipo
        WHEN af.id IS NOT NULL THEN 'Auto - ' || af.tipo
    END AS tipo_vehiculo,
    p.nombre AS propietario,
    p.identificacion
FROM vehiculo v
LEFT JOIN moto m ON v.id = m.id
LEFT JOIN auto_familiar af ON v.id = af.id
INNER JOIN persona p ON v.id_persona = p.id
WHERE v.placa = 'ABC-1234';

-- Listar todos los vehículos de una persona
SELECT 
    v.placa,
    v.marca,
    v.modelo,
    v.anio_fabricacion,
    CASE 
        WHEN m.id IS NOT NULL THEN 'Moto'
        WHEN af.id IS NOT NULL THEN 'Auto'
    END AS tipo,
    v.color,
    v.activo
FROM vehiculo v
LEFT JOIN moto m ON v.id = m.id
LEFT JOIN auto_familiar af ON v.id = af.id
WHERE v.id_persona = (SELECT id FROM persona WHERE identificacion = '1713175071')
ORDER BY v.fecha_creacion DESC;

-- Vehículos por marca
SELECT 
    v.marca,
    COUNT(*) AS cantidad,
    STRING_AGG(v.placa, ', ') AS placas
FROM vehiculo v
GROUP BY v.marca
ORDER BY cantidad DESC;


-- ============================================
-- 3. CONSULTAS ESTADÍSTICAS
-- ============================================

-- Estadísticas de personas por género
SELECT 
    pn.genero,
    COUNT(*) AS cantidad,
    ROUND(AVG(EXTRACT(YEAR FROM AGE(pn.fecha_nacimiento))), 2) AS edad_promedio
FROM persona_natural pn
GROUP BY pn.genero;

-- Estadísticas de personas jurídicas por actividad económica
SELECT 
    pj.actividad_economica,
    COUNT(*) AS cantidad,
    ROUND(AVG(EXTRACT(YEAR FROM AGE(pj.fecha_constitucion))), 2) AS años_promedio
FROM persona_juridica pj
GROUP BY pj.actividad_economica
ORDER BY cantidad DESC;

-- Estadísticas de vehículos por tipo y combustible
SELECT 
    af.tipo AS tipo_auto,
    af.combustible,
    COUNT(*) AS cantidad,
    ROUND(AVG(af.capacidad_maletero), 2) AS capacidad_promedio_maletero
FROM auto_familiar af
GROUP BY af.tipo, af.combustible
ORDER BY cantidad DESC;

-- Estadísticas de motos por tipo
SELECT 
    m.tipo AS tipo_moto,
    COUNT(*) AS cantidad,
    ROUND(AVG(v.cilindrada), 2) AS cilindrada_promedio,
    COUNT(CASE WHEN m.tiene_casco THEN 1 END) AS con_casco,
    COUNT(CASE WHEN NOT m.tiene_casco THEN 1 END) AS sin_casco
FROM moto m
INNER JOIN vehiculo v ON m.id = v.id
GROUP BY m.tipo
ORDER BY cantidad DESC;


-- ============================================
-- 4. CONSULTAS COMPLEJAS
-- ============================================

-- Personas con más de un vehículo
SELECT 
    p.identificacion,
    p.nombre,
    CASE 
        WHEN pn.id IS NOT NULL THEN 'Natural'
        WHEN pj.id IS NOT NULL THEN 'Jurídica'
    END AS tipo_persona,
    COUNT(v.id) AS total_vehiculos,
    STRING_AGG(v.placa || ' (' || v.marca || ' ' || v.modelo || ')', ', ') AS vehiculos
FROM persona p
LEFT JOIN persona_natural pn ON p.id = pn.id
LEFT JOIN persona_juridica pj ON p.id = pj.id
INNER JOIN vehiculo v ON p.id = v.id_persona
GROUP BY p.id, p.identificacion, p.nombre, pn.id, pj.id
HAVING COUNT(v.id) > 1
ORDER BY total_vehiculos DESC;

-- Vehículos más nuevos (últimos 3 años)
SELECT 
    v.placa,
    v.marca,
    v.modelo,
    v.anio_fabricacion,
    v.color,
    CASE 
        WHEN m.id IS NOT NULL THEN 'Moto'
        WHEN af.id IS NOT NULL THEN 'Auto'
    END AS tipo,
    p.nombre AS propietario
FROM vehiculo v
LEFT JOIN moto m ON v.id = m.id
LEFT JOIN auto_familiar af ON v.id = af.id
INNER JOIN persona p ON v.id_persona = p.id
WHERE v.anio_fabricacion >= EXTRACT(YEAR FROM CURRENT_DATE) - 3
ORDER BY v.anio_fabricacion DESC, v.marca;

-- Personas naturales menores de 30 años con vehículos
SELECT 
    p.identificacion,
    p.nombre || ' ' || pn.apellido AS nombre_completo,
    EXTRACT(YEAR FROM AGE(pn.fecha_nacimiento)) AS edad,
    pn.genero,
    COUNT(v.id) AS total_vehiculos
FROM persona p
INNER JOIN persona_natural pn ON p.id = pn.id
LEFT JOIN vehiculo v ON p.id = v.id_persona
WHERE EXTRACT(YEAR FROM AGE(pn.fecha_nacimiento)) < 30
GROUP BY p.id, p.identificacion, p.nombre, pn.apellido, pn.fecha_nacimiento, pn.genero
HAVING COUNT(v.id) > 0
ORDER BY edad;

-- Vehículos eléctricos o híbridos con sus propietarios
SELECT 
    v.placa,
    v.marca,
    v.modelo,
    af.combustible,
    af.tipo AS tipo_auto,
    p.nombre AS propietario,
    p.email
FROM vehiculo v
INNER JOIN auto_familiar af ON v.id = af.id
INNER JOIN persona p ON v.id_persona = p.id
WHERE af.combustible IN ('ELECTRICO', 'HIBRIDO')
ORDER BY af.combustible, v.marca;


-- ============================================
-- 5. CONSULTAS DE VALIDACIÓN
-- ============================================

-- Verificar cédulas ecuatorianas válidas (provincias 01-24)
SELECT 
    p.identificacion,
    p.nombre || ' ' || pn.apellido AS nombre_completo,
    SUBSTRING(p.identificacion, 1, 2) AS codigo_provincia,
    CASE 
        WHEN SUBSTRING(p.identificacion, 1, 2)::INTEGER BETWEEN 1 AND 24 THEN 'Válido'
        ELSE 'Inválido'
    END AS validacion_provincia
FROM persona p
INNER JOIN persona_natural pn ON p.id = pn.id
ORDER BY p.identificacion;

-- Verificar RUC (debe terminar en 001)
SELECT 
    p.identificacion AS ruc,
    pj.razon_social,
    SUBSTRING(p.identificacion, LENGTH(p.identificacion) - 2, 3) AS ultimos_digitos,
    CASE 
        WHEN p.identificacion LIKE '%001' THEN 'Válido'
        ELSE 'Inválido'
    END AS validacion_ruc
FROM persona p
INNER JOIN persona_juridica pj ON p.id = pj.id
ORDER BY p.identificacion;

-- Detectar emails duplicados (no debería haber por constraint UNIQUE)
SELECT 
    email,
    COUNT(*) AS cantidad
FROM persona
GROUP BY email
HAVING COUNT(*) > 1;

-- Detectar placas duplicadas (no debería haber por constraint UNIQUE)
SELECT 
    placa,
    COUNT(*) AS cantidad
FROM vehiculo
GROUP BY placa
HAVING COUNT(*) > 1;


-- ============================================
-- 6. CONSULTAS DE ACTUALIZACIÓN Y MANTENIMIENTO
-- ============================================

-- Actualizar teléfono de una persona
UPDATE persona
SET telefono = '0999888777'
WHERE identificacion = '1713175071';

-- Desactivar una persona (borrado lógico)
UPDATE persona
SET activo = false
WHERE identificacion = '1720345678';

-- Reactivar una persona
UPDATE persona
SET activo = true
WHERE identificacion = '1720345678';

-- Actualizar email de persona jurídica
UPDATE persona
SET email = 'nuevo.contacto@techsolutions.com'
WHERE identificacion = '1713175071001';

-- Cambiar estado civil de persona natural
UPDATE persona_natural pn
SET estado_civil = 'Casado'
FROM persona p
WHERE pn.id = p.id
AND p.identificacion = '1713175071';

-- Actualizar kilómetros (agregar columna primero si no existe)
-- ALTER TABLE vehiculo ADD COLUMN kilometraje INTEGER DEFAULT 0;
-- UPDATE vehiculo SET kilometraje = 50000 WHERE placa = 'ABC-1234';


-- ============================================
-- 7. CONSULTAS DE ELIMINACIÓN
-- ============================================

-- Eliminar vehículo (primero de tabla hija, luego de padre)
DELETE FROM moto WHERE id = (SELECT id FROM vehiculo WHERE placa = 'QUI-9012');
DELETE FROM vehiculo WHERE placa = 'QUI-9012';

-- Eliminar persona (CASCADE eliminará registros relacionados)
-- NOTA: Asegúrate de tener ON DELETE CASCADE en las foreign keys
DELETE FROM persona WHERE identificacion = '0923456789';

-- Ver personas inactivas (para posible limpieza)
SELECT 
    p.id,
    p.identificacion,
    p.nombre,
    p.activo,
    p.fecha_creacion
FROM persona p
WHERE p.activo = false
ORDER BY p.fecha_creacion;


-- ============================================
-- 8. VISTAS ÚTILES (OPCIONAL)
-- ============================================

-- Vista de personas completas
CREATE OR REPLACE VIEW v_personas_completas AS
SELECT 
    p.id,
    p.identificacion,
    p.nombre,
    p.telefono,
    p.email,
    p.direccion,
    p.activo,
    p.fecha_creacion,
    CASE 
        WHEN pn.id IS NOT NULL THEN 'Natural'
        WHEN pj.id IS NOT NULL THEN 'Jurídica'
    END AS tipo_persona,
    pn.apellido,
    pn.genero,
    pn.fecha_nacimiento,
    pn.estado_civil,
    pj.razon_social,
    pj.actividad_economica,
    pj.representante_legal,
    pj.fecha_constitucion
FROM persona p
LEFT JOIN persona_natural pn ON p.id = pn.id
LEFT JOIN persona_juridica pj ON p.id = pj.id;

-- Vista de vehículos completos
CREATE OR REPLACE VIEW v_vehiculos_completos AS
SELECT 
    v.id,
    v.placa,
    v.marca,
    v.modelo,
    v.anio_fabricacion,
    v.color,
    v.cilindrada,
    v.activo,
    v.fecha_creacion,
    CASE 
        WHEN m.id IS NOT NULL THEN 'Moto'
        WHEN af.id IS NOT NULL THEN 'Auto'
    END AS tipo_vehiculo,
    m.tipo AS tipo_moto,
    m.tiene_casco,
    af.tipo AS tipo_auto,
    af.combustible,
    af.puertas,
    af.ocupantes,
    af.capacidad_maletero,
    p.identificacion AS propietario_identificacion,
    p.nombre AS propietario_nombre
FROM vehiculo v
LEFT JOIN moto m ON v.id = m.id
LEFT JOIN auto_familiar af ON v.id = af.id
INNER JOIN persona p ON v.id_persona = p.id;

-- Usar las vistas
SELECT * FROM v_personas_completas WHERE activo = true;
SELECT * FROM v_vehiculos_completos WHERE marca = 'Toyota';
