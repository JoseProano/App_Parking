-- Script de datos de prueba para el microservicio de zonas y espacios
-- Zone Core - Parking System

-- Insertar zonas de estacionamiento
INSERT INTO zonas (id, nombre, descripcion, capacidad, tipo, estado) VALUES
    (gen_random_uuid(), 'Zona A', 'Zona principal nivel 1', 50, 'INTERNAL', true),
    (gen_random_uuid(), 'Zona B', 'Zona VIP nivel 1', 20, 'VIP', true),
    (gen_random_uuid(), 'Zona C', 'Zona discapacitados nivel 1', 10, 'INTERNAL', true),
    (gen_random_uuid(), 'Zona D', 'Zona general nivel 2', 40, 'EXTERNAL', true),
    (gen_random_uuid(), 'Zona E', 'Zona motos nivel sótano', 30, 'EXTERNAL', true);

-- Insertar espacios de estacionamiento para Zona A (General)
DO $$
DECLARE
    zona_a_id UUID;
    i INTEGER;
BEGIN
    SELECT id INTO zona_a_id FROM zonas WHERE nombre = 'Zona A';
    
    FOR i IN 1..15 LOOP
        INSERT INTO espacios (id, codigo, estado, reservado, orden, id_zona) VALUES
            (gen_random_uuid(), 'A-' || LPAD(i::TEXT, 3, '0'), 'AVAILABLE', false, i, zona_a_id);
    END LOOP;
END $$;

-- Insertar espacios de estacionamiento para Zona B (VIP)
DO $$
DECLARE
    zona_b_id UUID;
    i INTEGER;
BEGIN
    SELECT id INTO zona_b_id FROM zonas WHERE nombre = 'Zona B';
    
    FOR i IN 1..10 LOOP
        INSERT INTO espacios (id, codigo, estado, reservado, orden, id_zona) VALUES
            (gen_random_uuid(), 'B-' || LPAD(i::TEXT, 3, '0'), 'AVAILABLE', false, i, zona_b_id);
    END LOOP;
END $$;

-- Insertar espacios de estacionamiento para Zona C (Discapacitados)
DO $$
DECLARE
    zona_c_id UUID;
    i INTEGER;
BEGIN
    SELECT id INTO zona_c_id FROM zonas WHERE nombre = 'Zona C';
    
    FOR i IN 1..5 LOOP
        INSERT INTO espacios (id, codigo, estado, reservado, orden, id_zona) VALUES
            (gen_random_uuid(), 'C-' || LPAD(i::TEXT, 3, '0'), 'AVAILABLE', false, i, zona_c_id);
    END LOOP;
END $$;

-- Insertar espacios de estacionamiento para Zona D (General nivel 2)
DO $$
DECLARE
    zona_d_id UUID;
    i INTEGER;
BEGIN
    SELECT id INTO zona_d_id FROM zonas WHERE nombre = 'Zona D';
    
    FOR i IN 1..20 LOOP
        INSERT INTO espacios (id, codigo, estado, reservado, orden, id_zona) VALUES
            (gen_random_uuid(), 'D-' || LPAD(i::TEXT, 3, '0'), 'AVAILABLE', false, i, zona_d_id);
    END LOOP;
END $$;

-- Insertar espacios de estacionamiento para Zona E (Motos)
DO $$
DECLARE
    zona_e_id UUID;
    i INTEGER;
BEGIN
    SELECT id INTO zona_e_id FROM zonas WHERE nombre = 'Zona E';
    
    FOR i IN 1..15 LOOP
        INSERT INTO espacios (id, codigo, estado, reservado, orden, id_zona) VALUES
            (gen_random_uuid(), 'E-' || LPAD(i::TEXT, 3, '0'), 'AVAILABLE', false, i, zona_e_id);
    END LOOP;
END $$;

-- Marcar algunos espacios como ocupados para testing
UPDATE espacios SET estado = 'OCCUPIED', reservado = false 
WHERE codigo IN ('A-001', 'A-003', 'B-002', 'D-005');

-- Marcar algunos espacios como reservados
UPDATE espacios SET estado = 'AVAILABLE', reservado = true 
WHERE codigo IN ('A-002', 'B-001');

-- Marcar algunos espacios en mantenimiento
UPDATE espacios SET estado = 'MAINTENANCE', reservado = false 
WHERE codigo IN ('C-005', 'D-020');

-- Verificar datos insertados
SELECT 
    z.nombre as zona, 
    COUNT(s.id) as total_espacios,
    SUM(CASE WHEN s.estado = 'AVAILABLE' AND s.reservado = false THEN 1 ELSE 0 END) as disponibles,
    SUM(CASE WHEN s.estado = 'OCCUPIED' THEN 1 ELSE 0 END) as ocupados,
    SUM(CASE WHEN s.reservado = true THEN 1 ELSE 0 END) as reservados,
    SUM(CASE WHEN s.estado = 'MAINTENANCE' THEN 1 ELSE 0 END) as mantenimiento
FROM zonas z
LEFT JOIN espacios s ON s.id_zona = z.id
GROUP BY z.nombre
ORDER BY z.nombre;
