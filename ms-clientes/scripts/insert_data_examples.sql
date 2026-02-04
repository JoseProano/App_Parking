-- ============================================
-- SCRIPTS DE INSERCIÓN PARA BASE DE DATOS
-- Sistema de Gestión de Personas y Vehículos
-- ============================================

-- ============================================
-- 1. PERSONAS NATURALES
-- ============================================

-- Persona Natural 1: Juan Pérez
INSERT INTO persona (identificacion, nombre, telefono, email, direccion, activo, fecha_creacion)
VALUES (
    '1713175071',
    'Juan',
    '0987654321',
    'juan.perez@example.com',
    'Av. Amazonas N24-153 y Colón, Quito',
    true,
    CURRENT_TIMESTAMP
);

INSERT INTO persona_natural (id, apellido, genero, fecha_nacimiento, estado_civil)
VALUES (
    (SELECT id FROM persona WHERE identificacion = '1713175071'),
    'Pérez',
    'MASCULINO',
    '1990-05-15',
    'Soltero'
);

-- Persona Natural 2: María García
INSERT INTO persona (identificacion, nombre, telefono, email, direccion, activo, fecha_creacion)
VALUES (
    '1720345678',
    'María',
    '0998765432',
    'maria.garcia@example.com',
    'Calle García Moreno 456, Cuenca',
    true,
    CURRENT_TIMESTAMP
);

INSERT INTO persona_natural (id, apellido, genero, fecha_nacimiento, estado_civil)
VALUES (
    (SELECT id FROM persona WHERE identificacion = '1720345678'),
    'García',
    'FEMENINO',
    '1985-08-22',
    'Casado'
);

-- Persona Natural 3: Carlos Rodríguez
INSERT INTO persona (identificacion, nombre, telefono, email, direccion, activo, fecha_creacion)
VALUES (
    '0923456789',
    'Carlos',
    '0912345678',
    'carlos.rodriguez@example.com',
    'Malecón Simón Bolívar 123, Guayaquil',
    true,
    CURRENT_TIMESTAMP
);

INSERT INTO persona_natural (id, apellido, genero, fecha_nacimiento, estado_civil)
VALUES (
    (SELECT id FROM persona WHERE identificacion = '0923456789'),
    'Rodríguez',
    'MASCULINO',
    '1992-12-10',
    'Divorciado'
);

-- Persona Natural 4: Ana López (con formato internacional de teléfono)
INSERT INTO persona (identificacion, nombre, telefono, email, direccion, activo, fecha_creacion)
VALUES (
    '1805234567',
    'Ana',
    '+593987123456',
    'ana.lopez@example.com',
    'Av. Occidental N45-67, Quito',
    true,
    CURRENT_TIMESTAMP
);

INSERT INTO persona_natural (id, apellido, genero, fecha_nacimiento, estado_civil)
VALUES (
    (SELECT id FROM persona WHERE identificacion = '1805234567'),
    'López',
    'FEMENINO',
    '1988-03-25',
    'Unión Libre'
);


-- ============================================
-- 2. PERSONAS JURÍDICAS
-- ============================================

-- Persona Jurídica 1: TechSolutions S.A.
INSERT INTO persona (identificacion, nombre, telefono, email, direccion, activo, fecha_creacion)
VALUES (
    '1713175071001',
    'TechSolutions',
    '022345678',
    'contacto@techsolutions.com',
    'Edificio Torre Empresarial, Piso 10, Quito',
    true,
    CURRENT_TIMESTAMP
);

INSERT INTO persona_juridica (id, razon_social, actividad_economica, representante_legal, fecha_constitucion)
VALUES (
    (SELECT id FROM persona WHERE identificacion = '1713175071001'),
    'TechSolutions S.A.',
    'TECNOLOGIA',
    'Roberto Sánchez',
    '2015-06-20'
);

-- Persona Jurídica 2: Distribuidora Comercial del Norte Cía. Ltda.
INSERT INTO persona (identificacion, nombre, telefono, email, direccion, activo, fecha_creacion)
VALUES (
    '1720345678001',
    'Distribuidora Norte',
    '042567890',
    'ventas@distinorte.com',
    'Av. 9 de Octubre 234, Guayaquil',
    true,
    CURRENT_TIMESTAMP
);

INSERT INTO persona_juridica (id, razon_social, actividad_economica, representante_legal, fecha_constitucion)
VALUES (
    (SELECT id FROM persona WHERE identificacion = '1720345678001'),
    'Distribuidora Comercial del Norte Cía. Ltda.',
    'COMERCIO',
    'Patricia Morales',
    '2010-03-15'
);

-- Persona Jurídica 3: Constructora Andina S.A.
INSERT INTO persona (identificacion, nombre, telefono, email, direccion, activo, fecha_creacion)
VALUES (
    '0923456789001',
    'Constructora Andina',
    '072345123',
    'info@constructoraandina.com',
    'Av. Loja y Bolívar, Cuenca',
    true,
    CURRENT_TIMESTAMP
);

INSERT INTO persona_juridica (id, razon_social, actividad_economica, representante_legal, fecha_constitucion)
VALUES (
    (SELECT id FROM persona WHERE identificacion = '0923456789001'),
    'Constructora Andina S.A.',
    'CONSTRUCCION',
    'Ing. Fernando Torres',
    '2012-09-10'
);

-- Persona Jurídica 4: Clínica Salud Total
INSERT INTO persona (identificacion, nombre, telefono, email, direccion, activo, fecha_creacion)
VALUES (
    '1805234567001',
    'Clínica Salud Total',
    '022789456',
    'administracion@clinicasaludtotal.com',
    'Av. González Suárez N34-56, Quito',
    true,
    CURRENT_TIMESTAMP
);

INSERT INTO persona_juridica (id, razon_social, actividad_economica, representante_legal, fecha_constitucion)
VALUES (
    (SELECT id FROM persona WHERE identificacion = '1805234567001'),
    'Clínica Salud Total S.A.',
    'SALUD',
    'Dr. Miguel Ángel Ramírez',
    '2018-11-05'
);


-- ============================================
-- 3. VEHÍCULOS - MOTOS
-- ============================================

-- Moto 1: Yamaha MT-07 (Propietario: Juan Pérez)
INSERT INTO vehiculo (cilindrada, placa, marca, modelo, anio_fabricacion, color, activo, fecha_creacion, id_persona)
VALUES (
    689,
    'ABC-1234',
    'Yamaha',
    'MT-07',
    2022,
    'Azul Metalizado',
    true,
    CURRENT_TIMESTAMP,
    (SELECT id FROM persona WHERE identificacion = '1713175071')
);

INSERT INTO moto (id, tipo, tiene_casco)
VALUES (
    (SELECT id FROM vehiculo WHERE placa = 'ABC-1234'),
    'DEPORTIVA',
    true
);

-- Moto 2: Honda PCX 150 (Propietario: María García)
INSERT INTO vehiculo (cilindrada, placa, marca, modelo, anio_fabricacion, color, activo, fecha_creacion, id_persona)
VALUES (
    150,
    'GYE-5678',
    'Honda',
    'PCX 150',
    2021,
    'Blanco Perla',
    true,
    CURRENT_TIMESTAMP,
    (SELECT id FROM persona WHERE identificacion = '1720345678')
);

INSERT INTO moto (id, tipo, tiene_casco)
VALUES (
    (SELECT id FROM vehiculo WHERE placa = 'GYE-5678'),
    'SCOOTER',
    true
);

-- Moto 3: Suzuki V-Strom 650 (Propietario: TechSolutions S.A.)
INSERT INTO vehiculo (cilindrada, placa, marca, modelo, anio_fabricacion, color, activo, fecha_creacion, id_persona)
VALUES (
    645,
    'QUI-9012',
    'Suzuki',
    'V-Strom 650',
    2023,
    'Negro Mate',
    true,
    CURRENT_TIMESTAMP,
    (SELECT id FROM persona WHERE identificacion = '1713175071001')
);

INSERT INTO moto (id, tipo, tiene_casco)
VALUES (
    (SELECT id FROM vehiculo WHERE placa = 'QUI-9012'),
    'TOURING',
    true
);

-- Moto 4: KTM 390 Duke (Propietario: Carlos Rodríguez)
INSERT INTO vehiculo (cilindrada, placa, marca, modelo, anio_fabricacion, color, activo, fecha_creacion, id_persona)
VALUES (
    373,
    'CUE-3456',
    'KTM',
    '390 Duke',
    2022,
    'Naranja',
    true,
    CURRENT_TIMESTAMP,
    (SELECT id FROM persona WHERE identificacion = '0923456789')
);

INSERT INTO moto (id, tipo, tiene_casco)
VALUES (
    (SELECT id FROM vehiculo WHERE placa = 'CUE-3456'),
    'NAKED',
    false
);


-- ============================================
-- 4. VEHÍCULOS - AUTOS FAMILIARES
-- ============================================

-- Auto 1: Toyota Corolla (Propietario: Ana López)
INSERT INTO vehiculo (cilindrada, placa, marca, modelo, anio_fabricacion, color, activo, fecha_creacion, id_persona)
VALUES (
    1800,
    'PBB-7890',
    'Toyota',
    'Corolla XEI',
    2021,
    'Plateado',
    true,
    CURRENT_TIMESTAMP,
    (SELECT id FROM persona WHERE identificacion = '1805234567')
);

INSERT INTO auto_familiar (id, tipo, combustible, puertas, ocupantes, capacidad_maletero)
VALUES (
    (SELECT id FROM vehiculo WHERE placa = 'PBB-7890'),
    'SEDAN',
    'GASOLINA',
    4,
    5,
    470
);

-- Auto 2: Chevrolet Tracker (Propietario: Distribuidora Norte)
INSERT INTO vehiculo (cilindrada, placa, marca, modelo, anio_fabricacion, color, activo, fecha_creacion, id_persona)
VALUES (
    1200,
    'GYT-1122',
    'Chevrolet',
    'Tracker Premier',
    2023,
    'Rojo Pasión',
    true,
    CURRENT_TIMESTAMP,
    (SELECT id FROM persona WHERE identificacion = '1720345678001')
);

INSERT INTO auto_familiar (id, tipo, combustible, puertas, ocupantes, capacidad_maletero)
VALUES (
    (SELECT id FROM vehiculo WHERE placa = 'GYT-1122'),
    'SUV',
    'GASOLINA',
    4,
    5,
    520
);

-- Auto 3: Nissan Leaf (Propietario: Juan Pérez) - Vehículo eléctrico
INSERT INTO vehiculo (cilindrada, placa, marca, modelo, anio_fabricacion, color, activo, fecha_creacion, id_persona)
VALUES (
    0, -- Los vehículos eléctricos no tienen cilindrada tradicional
    'QUI-3344',
    'Nissan',
    'Leaf SL Plus',
    2022,
    'Blanco Brillante',
    true,
    CURRENT_TIMESTAMP,
    (SELECT id FROM persona WHERE identificacion = '1713175071')
);

INSERT INTO auto_familiar (id, tipo, combustible, puertas, ocupantes, capacidad_maletero)
VALUES (
    (SELECT id FROM vehiculo WHERE placa = 'QUI-3344'),
    'HATCHBACK',
    'ELECTRICO',
    4,
    5,
    385
);

-- Auto 4: Ford Ranger (Propietario: Constructora Andina)
INSERT INTO vehiculo (cilindrada, placa, marca, modelo, anio_fabricacion, color, activo, fecha_creacion, id_persona)
VALUES (
    3200,
    'CUE-5566',
    'Ford',
    'Ranger XLT 4x4',
    2023,
    'Gris Oxford',
    true,
    CURRENT_TIMESTAMP,
    (SELECT id FROM persona WHERE identificacion = '0923456789001')
);

INSERT INTO auto_familiar (id, tipo, combustible, puertas, ocupantes, capacidad_maletero)
VALUES (
    (SELECT id FROM vehiculo WHERE placa = 'CUE-5566'),
    'PICKUP',
    'DIESEL',
    4,
    5,
    1250
);

-- Auto 5: Kia Carnival (Propietario: Clínica Salud Total)
INSERT INTO vehiculo (cilindrada, placa, marca, modelo, anio_fabricacion, color, activo, fecha_creacion, id_persona)
VALUES (
    3500,
    'QUI-7788',
    'Kia',
    'Carnival SX',
    2022,
    'Negro Ebony',
    true,
    CURRENT_TIMESTAMP,
    (SELECT id FROM persona WHERE identificacion = '1805234567001')
);

INSERT INTO auto_familiar (id, tipo, combustible, puertas, ocupantes, capacidad_maletero)
VALUES (
    (SELECT id FROM vehiculo WHERE placa = 'QUI-7788'),
    'MINIVAN',
    'GASOLINA',
    5,
    8,
    960
);

-- Auto 6: Toyota Prius (Propietario: María García) - Vehículo híbrido
INSERT INTO vehiculo (cilindrada, placa, marca, modelo, anio_fabricacion, color, activo, fecha_creacion, id_persona)
VALUES (
    1800,
    'GYE-9900',
    'Toyota',
    'Prius Hybrid',
    2021,
    'Verde Esmeralda',
    true,
    CURRENT_TIMESTAMP,
    (SELECT id FROM persona WHERE identificacion = '1720345678')
);

INSERT INTO auto_familiar (id, tipo, combustible, puertas, ocupantes, capacidad_maletero)
VALUES (
    (SELECT id FROM vehiculo WHERE placa = 'GYE-9900'),
    'SEDAN',
    'HIBRIDO',
    4,
    5,
    502
);


-- ============================================
-- CONSULTAS DE VERIFICACIÓN
-- ============================================

-- Ver todas las personas naturales con sus datos completos
SELECT 
    p.id,
    p.identificacion,
    p.nombre || ' ' || pn.apellido AS nombre_completo,
    pn.genero,
    pn.fecha_nacimiento,
    EXTRACT(YEAR FROM AGE(pn.fecha_nacimiento)) AS edad,
    pn.estado_civil,
    p.telefono,
    p.email,
    p.direccion,
    p.activo,
    p.fecha_creacion
FROM persona p
INNER JOIN persona_natural pn ON p.id = pn.id
ORDER BY p.fecha_creacion DESC;

-- Ver todas las personas jurídicas con sus datos completos
SELECT 
    p.id,
    p.identificacion AS ruc,
    pj.razon_social,
    p.nombre AS nombre_comercial,
    pj.actividad_economica,
    pj.representante_legal,
    pj.fecha_constitucion,
    EXTRACT(YEAR FROM AGE(pj.fecha_constitucion)) AS años_constitucion,
    p.telefono,
    p.email,
    p.direccion,
    p.activo
FROM persona p
INNER JOIN persona_juridica pj ON p.id = pj.id
ORDER BY pj.fecha_constitucion DESC;

-- Ver todas las motos con información del propietario
SELECT 
    v.placa,
    v.marca,
    v.modelo,
    v.anio_fabricacion,
    m.tipo AS tipo_moto,
    v.cilindrada,
    v.color,
    CASE WHEN m.tiene_casco THEN 'Sí' ELSE 'No' END AS tiene_casco,
    p.nombre AS propietario,
    p.identificacion,
    v.activo
FROM vehiculo v
INNER JOIN moto m ON v.id = m.id
INNER JOIN persona p ON v.id_persona = p.id
ORDER BY v.fecha_creacion DESC;

-- Ver todos los autos familiares con información del propietario
SELECT 
    v.placa,
    v.marca,
    v.modelo,
    v.anio_fabricacion,
    af.tipo AS tipo_auto,
    af.combustible,
    v.cilindrada,
    af.puertas,
    af.ocupantes,
    af.capacidad_maletero,
    v.color,
    p.nombre AS propietario,
    p.identificacion,
    v.activo
FROM vehiculo v
INNER JOIN auto_familiar af ON v.id = af.id
INNER JOIN persona p ON v.id_persona = p.id
ORDER BY v.fecha_creacion DESC;

-- Contar vehículos por propietario
SELECT 
    p.identificacion,
    p.nombre,
    COUNT(v.id) AS total_vehiculos,
    COUNT(CASE WHEN m.id IS NOT NULL THEN 1 END) AS motos,
    COUNT(CASE WHEN af.id IS NOT NULL THEN 1 END) AS autos
FROM persona p
LEFT JOIN vehiculo v ON p.id = v.id_persona
LEFT JOIN moto m ON v.id = m.id
LEFT JOIN auto_familiar af ON v.id = af.id
GROUP BY p.id, p.identificacion, p.nombre
HAVING COUNT(v.id) > 0
ORDER BY total_vehiculos DESC;

-- Estadísticas generales
SELECT 
    (SELECT COUNT(*) FROM persona_natural) AS total_personas_naturales,
    (SELECT COUNT(*) FROM persona_juridica) AS total_personas_juridicas,
    (SELECT COUNT(*) FROM moto) AS total_motos,
    (SELECT COUNT(*) FROM auto_familiar) AS total_autos,
    (SELECT COUNT(*) FROM vehiculo) AS total_vehiculos;
