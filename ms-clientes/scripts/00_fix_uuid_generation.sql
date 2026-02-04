-- ============================================
-- SCRIPT PARA CORREGIR GENERACIÓN DE UUID
-- Ejecutar ANTES de los scripts de inserción
-- ============================================

-- Agregar generación automática de UUID en la columna id de persona
ALTER TABLE persona 
ALTER COLUMN id SET DEFAULT gen_random_uuid();

-- Agregar generación automática de UUID en la columna id de vehiculo
ALTER TABLE vehiculo 
ALTER COLUMN id SET DEFAULT gen_random_uuid();

-- Verificar que se aplicaron los cambios
SELECT 
    table_name, 
    column_name, 
    column_default
FROM information_schema.columns
WHERE table_name IN ('persona', 'vehiculo') 
AND column_name = 'id';

-- ============================================
-- NOTA: Después de ejecutar este script,
-- los INSERT sin especificar el campo 'id'
-- generarán automáticamente un UUID
-- ============================================
