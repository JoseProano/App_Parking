-- ============================================
-- ALTERNATIVA: Scripts con gen_random_uuid() explícito
-- Usar si NO puedes ejecutar ALTER TABLE
-- ============================================

-- Persona Natural 1: Juan Pérez
INSERT INTO persona (id, identificacion, nombre, telefono, email, direccion, activo, fecha_creacion)
VALUES (
    gen_random_uuid(),
    '1713175071',
    'Juan',
    '0987654321',
    'juan.perez.alt@example.com',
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

-- ALTERNATIVA 2: Usar RETURNING para capturar el ID generado
WITH nueva_persona AS (
    INSERT INTO persona (id, identificacion, nombre, telefono, email, direccion, activo, fecha_creacion)
    VALUES (
        gen_random_uuid(),
        '1720345678',
        'María',
        '0998765432',
        'maria.garcia.alt@example.com',
        'Calle García Moreno 456, Cuenca',
        true,
        CURRENT_TIMESTAMP
    )
    RETURNING id
)
INSERT INTO persona_natural (id, apellido, genero, fecha_nacimiento, estado_civil)
SELECT id, 'García', 'FEMENINO', '1985-08-22', 'Casado'
FROM nueva_persona;
