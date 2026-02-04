# Sistema de Tickets de Estacionamiento - GraphQL

Sistema completo de gestión de tickets de estacionamiento con arquitectura de microservicios y API GraphQL.

## Arquitectura

El sistema está compuesto por 3 componentes principales:

1. **GraphQL API** (Node.js + TypeScript + Apollo Server)
2. **Microservicio de Zonas** (Java Spring Boot - zone_core)
3. **Microservicio de Clientes** (Java Spring Boot - ms-clientes)

## Requisitos Previos

- Node.js 18+
- Java 17+
- PostgreSQL 14+
- Maven 3.8+

## Configuración de Bases de Datos

### 1. Crear las bases de datos en PostgreSQL

```sql
-- Base de datos para GraphQL Service
CREATE DATABASE db_parkin_tickets;

-- Base de datos para Zone Core Service
CREATE DATABASE db_parking_zones;

-- Base de datos para MS-Clientes Service
CREATE DATABASE db_parking_clientes;
```

### 2. Cargar datos de prueba

#### Para Zone Core:
```bash
cd zone_core
psql -U postgres -d db_parking_zones -f scripts/test_data.sql
```

#### Para MS-Clientes:
```bash
cd ms-clientes
psql -U postgres -d db_parking_clientes -f scripts/test_data.sql
```

## Configuración de Microservicios

### Zone Core (Puerto 8080)

1. Configurar `application.yaml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/db_parking_zones
    username: postgres
    password: root
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

server:
  port: 8080
```

2. Compilar y ejecutar:
```bash
cd zone_core
mvn clean install
mvn spring-boot:run
```

### MS-Clientes (Puerto 8081)

1. Configurar `application.yaml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/db_parking_clientes
    username: postgres
    password: root
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

server:
  port: 8081
```

2. Compilar y ejecutar:
```bash
cd ms-clientes
mvn clean install
mvn spring-boot:run
```

### GraphQL API (Puerto 4000)

1. Instalar dependencias:
```bash
npm install
```

2. Configurar `.env` (ya está configurado):
```env
PORT=4000
NODE_ENV=development

# Base de Datos
DB_HOST=localhost
DB_PORT=5432
DB_USERNAME=postgres
DB_PASSWORD=root
DB_NAME=db_parkin_tickets

# URLs de Microservicios
ZONE_SERVICE_URL=http://localhost:8080/api
PERSONA_SERVICE_URL=http://localhost:8081/api
```

3. Ejecutar en modo desarrollo:
```bash
npm run dev
```

## Endpoints Implementados

### Zone Core (http://localhost:8080/api)

#### Zonas
- `GET /zones` - Obtener todas las zonas
- `GET /zones/{id}` - Obtener zona por ID
- `POST /zones` - Crear nueva zona
- `PUT /zones/{id}` - Actualizar zona
- `DELETE /zones/{id}` - Eliminar zona

#### Espacios
- `GET /spaces` - Obtener todos los espacios
- `GET /spaces/{id}` - Obtener espacio por ID
- `GET /spaces/zone/{zoneId}` - Obtener espacios de una zona
- `GET /spaces/available` - Obtener espacios disponibles
- `GET /spaces/code/{code}` - Obtener espacio por código
- `PATCH /spaces/{id}/status?status={AVAILABLE|OCCUPIED|MAINTENANCE}` - Actualizar estado
- `POST /spaces` - Crear nuevo espacio
- `PUT /spaces/{id}` - Actualizar espacio
- `DELETE /spaces/{id}` - Eliminar espacio

### MS-Clientes (http://localhost:8081/api)

#### Personas
- `GET /personas` - Obtener todas las personas
- `GET /personas/{identificacion}` - Obtener persona por identificación
- `GET /personas/id/{id}` - Obtener persona por ID

#### Vehículos
- `GET /vehiculos` - Obtener todos los vehículos
- `GET /vehiculos/{placa}` - Obtener vehículo por placa
- `GET /vehiculos/id/{id}` - Obtener vehículo por ID
- `GET /vehiculos/propietario/{propietarioId}` - Obtener vehículos de un propietario

### GraphQL API (http://localhost:4000/graphql)

#### Queries

```graphql
# Obtener todos los tickets
query {
  tickets {
    id
    codigoTicket
    personaNombre
    vehiculoPlaca
    zonaNombre
    espacioCodigo
    estado
    fechaIngreso
    fechaSalida
  }
}

# Obtener ticket por código
query {
  ticket(codigoTicket: "TICK-123456-ABC") {
    id
    codigoTicket
    personaNombre
    vehiculoPlaca
    zonaNombre
    espacioCodigo
    estado
  }
}

# Obtener tickets de una persona
query {
  ticketsByPersona(identificacion: "1712345678") {
    codigoTicket
    vehiculoPlaca
    estado
    fechaIngreso
  }
}

# Obtener tickets de un vehículo
query {
  ticketsByVehiculo(placa: "ABC-123") {
    codigoTicket
    personaNombre
    estado
    fechaIngreso
  }
}

# Obtener tickets activos
query {
  ticketsActivos {
    codigoTicket
    personaNombre
    vehiculoPlaca
    espacioCodigo
  }
}

# Obtener estadísticas
query {
  estadisticasTickets {
    total
    activos
    cerrados
    anulados
    promedioTiempoMinutos
  }
}
```

#### Mutations

```graphql
# Emitir un nuevo ticket
mutation {
  emitirTicket(
    personaIdentificacion: "1712345678"
    vehiculoPlaca: "ABC-123"
    zonaId: "uuid-de-zona" # Opcional
  ) {
    id
    codigoTicket
    espacioCodigo
    zonaNombre
    fechaIngreso
  }
}

# Cerrar un ticket (registrar salida)
mutation {
  cerrarTicket(ticketId: "uuid-del-ticket") {
    id
    codigoTicket
    fechaSalida
    tiempoEstacionado
    estado
  }
}

# Anular un ticket
mutation {
  anularTicket(ticketId: "uuid-del-ticket") {
    id
    codigoTicket
    estado
  }
}
```

## Datos de Prueba

### Personas de Prueba
- **Juan Pérez**: Identificación `1712345678`, Email: `juan.perez@email.com`
- **María González**: Identificación `1723456789`, Email: `maria.gonzalez@email.com`
- **Carlos Rodríguez**: Identificación `1734567890`, Email: `carlos.rodriguez@email.com`
- **Ana Martínez**: Identificación `1745678901`, Email: `ana.martinez@email.com`
- **Luis Hernández**: Identificación `1756789012`, Email: `luis.hernandez@email.com`

### Vehículos de Prueba
- **ABC-123**: Chevrolet Sail 2020 (Juan Pérez)
- **DEF-456**: Toyota Corolla 2021 (María González)
- **GHI-789**: Nissan Pathfinder 2019 (Carlos Rodríguez)
- **JKL-012**: Hyundai i10 2022 (Ana Martínez)
- **PQR-678**: Yamaha FZ 2021 - Moto (Luis Hernández)
- **STU-901**: Honda CB 2020 - Moto (Juan Pérez)

### Zonas de Estacionamiento
- **Zona A**: General nivel 1 (15 espacios)
- **Zona B**: VIP nivel 1 (10 espacios)
- **Zona C**: Discapacitados nivel 1 (5 espacios)
- **Zona D**: General nivel 2 (20 espacios)
- **Zona E**: Motos sótano (15 espacios)

## Flujo de Prueba Completo

1. **Iniciar todos los servicios**
   ```bash
   # Terminal 1 - Zone Core
   cd zone_core && mvn spring-boot:run
   
   # Terminal 2 - MS-Clientes
   cd ms-clientes && mvn spring-boot:run
   
   # Terminal 3 - GraphQL API
   npm run dev
   ```

2. **Verificar que los microservicios funcionan**
   ```bash
   # Zone Core
   curl http://localhost:8080/api/zones/welcome
   
   # MS-Clientes
   curl http://localhost:8081/api/personas
   ```

3. **Acceder al GraphQL Playground**
   - Abrir navegador en: http://localhost:4000/graphql

4. **Emitir un ticket de prueba**
   ```graphql
   mutation {
     emitirTicket(
       personaIdentificacion: "1712345678"
       vehiculoPlaca: "ABC-123"
     ) {
       id
       codigoTicket
       espacioCodigo
       zonaNombre
       fechaIngreso
     }
   }
   ```

5. **Consultar tickets activos**
   ```graphql
   query {
     ticketsActivos {
       codigoTicket
       personaNombre
       vehiculoPlaca
       espacioCodigo
       fechaIngreso
     }
   }
   ```

6. **Cerrar el ticket**
   ```graphql
   mutation {
     cerrarTicket(ticketId: "id-del-ticket-creado") {
       codigoTicket
       fechaSalida
       tiempoEstacionado
       estado
     }
   }
   ```

## Troubleshooting

### Error: No se puede conectar a PostgreSQL
- Verificar que PostgreSQL esté corriendo
- Verificar credenciales en archivos de configuración
- Verificar que las bases de datos existan

### Error: Puerto ya en uso
- Cambiar puertos en archivos de configuración
- Verificar que no haya otros servicios usando los puertos 4000, 8080, 8081

### Error: Cannot find module
- Ejecutar `npm install` en el directorio raíz
- Verificar que Node.js esté actualizado

## Estructura del Proyecto

```
.
├── index.ts                 # Punto de entrada GraphQL
├── entities/               # Entidades TypeORM
├── resolvers/              # Resolvers GraphQL
│   ├── queries/
│   └── mutations/
├── services/               # Lógica de negocio
├── typeDefs/               # Esquema GraphQL
├── utils/                  # Utilidades
├── zone_core/              # Microservicio Java - Zonas
│   └── scripts/           # Scripts SQL
└── ms-clientes/            # Microservicio Java - Clientes
    └── scripts/           # Scripts SQL
```

## Tecnologías Utilizadas

- **Backend GraphQL**: Node.js, TypeScript, Apollo Server, TypeORM
- **Microservicios**: Java 17, Spring Boot, Spring Data JPA
- **Base de Datos**: PostgreSQL
- **ORM**: TypeORM (Node.js), Hibernate (Java)
- **API**: GraphQL, REST

## Autor

Proyecto de Aplicaciones Distribuidas - ESPE

## Licencia

ISC
