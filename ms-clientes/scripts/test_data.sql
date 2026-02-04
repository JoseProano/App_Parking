-- Script de datos de prueba para el microservicio de clientes
-- MS-Clientes - Parking System

-- Insertar Personas Naturales
INSERT INTO persona (id, identificacion, nombre, telefono, email, direccion, activo, fecha_creacion) VALUES
    (gen_random_uuid(), '1712345678', 'Juan Pérez Gómez', '0991234567', 'juan.perez@email.com', 'Av. 6 de Diciembre N45-123', true, CURRENT_TIMESTAMP),
    (gen_random_uuid(), '1723456789', 'María González López', '0987654321', 'maria.gonzalez@email.com', 'Calle La Gasca E12-456', true, CURRENT_TIMESTAMP),
    (gen_random_uuid(), '1734567890', 'Carlos Rodríguez Sánchez', '0998765432', 'carlos.rodriguez@email.com', 'Av. República del Salvador N34-789', true, CURRENT_TIMESTAMP),
    (gen_random_uuid(), '1745678901', 'Ana Martínez Torres', '0976543210', 'ana.martinez@email.com', 'Calle Portugal E10-234', true, CURRENT_TIMESTAMP),
    (gen_random_uuid(), '1756789012', 'Luis Hernández Ruiz', '0965432109', 'luis.hernandez@email.com', 'Av. Amazonas N23-567', true, CURRENT_TIMESTAMP);

-- Insertar datos adicionales en persona_natural
DO $$
DECLARE
    persona_id UUID;
BEGIN
    SELECT id INTO persona_id FROM persona WHERE identificacion = '1712345678';
    INSERT INTO persona_natural (id, apellido, fecha_nacimiento, genero, estado_civil) VALUES
        (persona_id, 'Pérez Gómez', '1990-05-15', 'MASCULINO', 'SOLTERO');
    
    SELECT id INTO persona_id FROM persona WHERE identificacion = '1723456789';
    INSERT INTO persona_natural (id, apellido, fecha_nacimiento, genero, estado_civil) VALUES
        (persona_id, 'González López', '1985-08-22', 'FEMENINO', 'CASADA');
    
    SELECT id INTO persona_id FROM persona WHERE identificacion = '1734567890';
    INSERT INTO persona_natural (id, apellido, fecha_nacimiento, genero, estado_civil) VALUES
        (persona_id, 'Rodríguez Sánchez', '1992-03-10', 'MASCULINO', 'CASADO');
    
    SELECT id INTO persona_id FROM persona WHERE identificacion = '1745678901';
    INSERT INTO persona_natural (id, apellido, fecha_nacimiento, genero, estado_civil) VALUES
        (persona_id, 'Martínez Torres', '1988-11-30', 'FEMENINO', 'SOLTERA');
    
    SELECT id INTO persona_id FROM persona WHERE identificacion = '1756789012';
    INSERT INTO persona_natural (id, apellido, fecha_nacimiento, genero, estado_civil) VALUES
        (persona_id, 'Hernández Ruiz', '1995-07-18', 'MASCULINO', 'SOLTERO');
END $$;

-- Insertar Personas Jurídicas
INSERT INTO persona (id, identificacion, nombre, telefono, email, direccion, activo, fecha_creacion) VALUES
    (gen_random_uuid(), '1791234567001', 'Corporación XYZ S.A.', '0223456789', 'contacto@corporacionxyz.com', 'Av. Naciones Unidas E6-89', true, CURRENT_TIMESTAMP),
    (gen_random_uuid(), '1792345678001', 'Comercial ABC Cía. Ltda.', '0224567890', 'info@comercialabc.com', 'Calle Eloy Alfaro N44-123', true, CURRENT_TIMESTAMP);

-- Insertar datos adicionales en persona_juridica
DO $$
DECLARE
    persona_id UUID;
BEGIN
    SELECT id INTO persona_id FROM persona WHERE identificacion = '1791234567001';
    INSERT INTO persona_juridica (id, razon_social, actividad_economica, representante_legal, fecha_constitucion) VALUES
        (persona_id, 'CORPORACION XYZ SOCIEDAD ANONIMA', 'SERVICIOS', 'Juan Pérez Gómez', '2015-03-15');
    
    SELECT id INTO persona_id FROM persona WHERE identificacion = '1792345678001';
    INSERT INTO persona_juridica (id, razon_social, actividad_economica, representante_legal, fecha_constitucion) VALUES
        (persona_id, 'COMERCIAL ABC COMPAÑIA LIMITADA', 'COMERCIO', 'María González López', '2018-07-20');
END $$;

-- Insertar Vehículos (Autos Familiares)
DO $$
DECLARE
    juan_id UUID;
    maria_id UUID;
    carlos_id UUID;
    ana_id UUID;
    corp_id UUID;
BEGIN
    SELECT id INTO juan_id FROM persona WHERE identificacion = '1712345678';
    SELECT id INTO maria_id FROM persona WHERE identificacion = '1723456789';
    SELECT id INTO carlos_id FROM persona WHERE identificacion = '1734567890';
    SELECT id INTO ana_id FROM persona WHERE identificacion = '1745678901';
    SELECT id INTO corp_id FROM persona WHERE identificacion = '1791234567001';
    
    -- Auto de Juan
    INSERT INTO vehiculo (id, cilindrada, placa, marca, modelo, anio_fabricacion, color, id_persona, activo, fecha_creacion) VALUES
        (gen_random_uuid(), 1600, 'ABC-123', 'Chevrolet', 'Sail', 2020, 'Rojo', juan_id, true, CURRENT_TIMESTAMP);
    
    INSERT INTO auto_familiar (id, tipo, combustible, ocupantes, puertas, capacidad_maletero) VALUES
        ((SELECT id FROM vehiculo WHERE placa = 'ABC-123'), 'SEDAN', 'GASOLINA', 5, 4, 400);
    
    -- Auto de María
    INSERT INTO vehiculo (id, cilindrada, placa, marca, modelo, anio_fabricacion, color, id_persona, activo, fecha_creacion) VALUES
        (gen_random_uuid(), 2000, 'DEF-456', 'Toyota', 'Corolla', 2021, 'Blanco', maria_id, true, CURRENT_TIMESTAMP);
    
    INSERT INTO auto_familiar (id, tipo, combustible, ocupantes, puertas, capacidad_maletero) VALUES
        ((SELECT id FROM vehiculo WHERE placa = 'DEF-456'), 'SEDAN', 'GASOLINA', 5, 4, 450);
    
    -- Auto de Carlos
    INSERT INTO vehiculo (id, cilindrada, placa, marca, modelo, anio_fabricacion, color, id_persona, activo, fecha_creacion) VALUES
        (gen_random_uuid(), 2500, 'GHI-789', 'Nissan', 'Pathfinder', 2019, 'Negro', carlos_id, true, CURRENT_TIMESTAMP);
    
    INSERT INTO auto_familiar (id, tipo, combustible, ocupantes, puertas, capacidad_maletero) VALUES
        ((SELECT id FROM vehiculo WHERE placa = 'GHI-789'), 'SUV', 'DIESEL', 7, 5, 550);
    
    -- Auto de Ana
    INSERT INTO vehiculo (id, cilindrada, placa, marca, modelo, anio_fabricacion, color, id_persona, activo, fecha_creacion) VALUES
        (gen_random_uuid(), 1400, 'JKL-012', 'Hyundai', 'i10', 2022, 'Azul', ana_id, true, CURRENT_TIMESTAMP);
    
    INSERT INTO auto_familiar (id, tipo, combustible, ocupantes, puertas, capacidad_maletero) VALUES
        ((SELECT id FROM vehiculo WHERE placa = 'JKL-012'), 'HATCHBACK', 'GASOLINA', 5, 4, 250);
    
    -- Auto corporativo
    INSERT INTO vehiculo (id, cilindrada, placa, marca, modelo, anio_fabricacion, color, id_persona, activo, fecha_creacion) VALUES
        (gen_random_uuid(), 3000, 'MNO-345', 'Ford', 'Explorer', 2023, 'Gris', corp_id, true, CURRENT_TIMESTAMP);
    
    INSERT INTO auto_familiar (id, tipo, combustible, ocupantes, puertas, capacidad_maletero) VALUES
        ((SELECT id FROM vehiculo WHERE placa = 'MNO-345'), 'SUV', 'GASOLINA', 7, 5, 600);
END $$;

-- Insertar Motocicletas
DO $$
DECLARE
    luis_id UUID;
    juan_id UUID;
BEGIN
    SELECT id INTO luis_id FROM persona WHERE identificacion = '1756789012';
    SELECT id INTO juan_id FROM persona WHERE identificacion = '1712345678';
    
    -- Moto de Luis
    INSERT INTO vehiculo (id, cilindrada, placa, marca, modelo, anio_fabricacion, color, id_persona, activo, fecha_creacion) VALUES
        (gen_random_uuid(), 200, 'PQR-678', 'Yamaha', 'FZ', 2021, 'Azul', luis_id, true, CURRENT_TIMESTAMP);
    
    INSERT INTO moto (id, tipo, tiene_casco) VALUES
        ((SELECT id FROM vehiculo WHERE placa = 'PQR-678'), 'DEPORTIVA', true);
    
    -- Moto de Juan (tiene auto y moto)
    INSERT INTO vehiculo (id, cilindrada, placa, marca, modelo, anio_fabricacion, color, id_persona, activo, fecha_creacion) VALUES
        (gen_random_uuid(), 150, 'STU-901', 'Honda', 'CB', 2020, 'Rojo', juan_id, true, CURRENT_TIMESTAMP);
    
    INSERT INTO moto (id, tipo, tiene_casco) VALUES
        ((SELECT id FROM vehiculo WHERE placa = 'STU-901'), 'SCOOTER', true);
END $$;

-- Verificar datos insertados
SELECT 'Personas Naturales' as tipo, COUNT(*) as total FROM persona_natural
UNION ALL
SELECT 'Personas Jurídicas' as tipo, COUNT(*) as total FROM persona_juridica
UNION ALL
SELECT 'Autos' as tipo, COUNT(*) as total FROM auto_familiar
UNION ALL
SELECT 'Motos' as tipo, COUNT(*) as total FROM moto;

-- Mostrar personas con sus vehículos
SELECT 
    p.identificacion,
    p.nombre,
    v.placa,
    v.marca,
    v.modelo,
    CASE 
        WHEN af.id IS NOT NULL THEN 'Auto'
        WHEN m.id IS NOT NULL THEN 'Moto'
        ELSE 'Otro'
    END as tipo_vehiculo,
    v.activo
FROM persona p
LEFT JOIN vehiculo v ON v.id_persona = p.id
LEFT JOIN auto_familiar af ON af.id = v.id
LEFT JOIN moto m ON m.id = v.id
ORDER BY p.nombre, v.placa;
