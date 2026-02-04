# Sistema de Tickets de Estacionamiento - Arquitectura de Microservicios

Sistema completo de gestión de tickets de estacionamiento implementado con arquitectura de microservicios, mensajería RabbitMQ y GraphQL.

## 🏗️ Arquitectura

```
┌─────────────────────────────────────────────────────────────┐
│                    Cliente / Frontend                        │
└────────────────────┬────────────────────────────────────────┘
                     │ HTTP
                     ▼
┌─────────────────────────────────────────────────────────────┐
│              GraphQL API (Tickets Service)                   │
│                  Puerto: 4000                                │
│              Apollo Server + TypeScript                      │
└──────┬───────────────────────────────────┬──────────────────┘
       │ HTTP                              │ HTTP
       ▼                                   ▼
┌──────────────────────┐         ┌──────────────────────┐
│   Zone Core Service  │         │   MS-Clientes        │
│     Puerto: 8080     │         │   Puerto: 8081       │
│  Spring Boot + Java  │         │ Spring Boot + Java   │
└──────┬───────────────┘         └──────┬───────────────┘
       │                                 │
       │    RabbitMQ Messages           │
       └────────────┬───────────────────┘
                    ▼
         ┌─────────────────────┐
         │      RabbitMQ        │
         │  Puerto: 5672/15672  │
         └──────────┬───────────┘
                    │
                    ▼
         ┌─────────────────────┐
         │ Notification Service │
         │    Puerto: 3001      │
         │   NestJS + TypeORM   │
         └─────────────────────┘

Bases de Datos PostgreSQL:
- db_parking_zones (Puerto 5432)
- db_clientes (Puerto 5433)
- db_parkin_tickets (Puerto 5434)
- notification_service_db (Puerto 5435)
```

## 🚀 Servicios

### 1. **GraphQL Tickets Service** (Puerto 4000)
- Servicio principal de gestión de tickets
- Agrega datos de Zone Core y MS-Clientes
- Apollo Server 4 + TypeScript + TypeORM
- **Endpoints GraphQL**: `http://localhost:4000`

### 2. **Zone Core Service** (Puerto 8080)
- Gestión de zonas y espacios de estacionamiento
- Spring Boot 3.5.7 + Java 21
- Envía notificaciones a RabbitMQ
- **REST API**: `http://localhost:8080/api`

### 3. **MS-Clientes Service** (Puerto 8081)
- Gestión de personas (naturales/jurídicas) y vehículos
- Spring Boot 4.0.0 + Java 21
- Envía notificaciones a RabbitMQ
- **REST API**: `http://localhost:8081/api`

### 4. **Notification Service** (Puerto 3001)
- Consume mensajes de RabbitMQ
- Almacena notificaciones en base de datos
- NestJS + TypeORM
- **REST API**: `http://localhost:3001`

### 5. **RabbitMQ** (Puertos 5672/15672)
- Message broker para comunicación asíncrona
- **Management UI**: `http://localhost:15672`
- Usuario: `admin` / Contraseña: `admin`

## 📋 Prerrequisitos

- **Docker** >= 20.10
- **Docker Compose** >= 2.0
- Puertos disponibles: 4000, 5432-5435, 5672, 8080-8081, 15672

## 🔧 Instalación y Ejecución

### Opción 1: Usando Docker Compose (Recomendado)

```bash
# 1. Clonar el repositorio
cd Tickets_GraphQL

# 2. Construir y levantar todos los servicios
docker-compose up -d --build

# 3. Ver logs de todos los servicios
docker-compose logs -f

# 4. Ver logs de un servicio específico
docker-compose logs -f zone-core
docker-compose logs -f ms-clientes
docker-compose logs -f tickets-graphql
docker-compose logs -f notification-service

# 5. Verificar estado de los servicios
docker-compose ps

# 6. Detener todos los servicios
docker-compose down

# 7. Detener y eliminar volúmenes (CUIDADO: borra las bases de datos)
docker-compose down -v
```

### Opción 2: Desarrollo Local

#### Zone Core Service
```bash
cd zone_core
./mvnw spring-boot:run
```

#### MS-Clientes Service
```bash
cd ms-clientes
./mvnw spring-boot:run
```

#### Notification Service
```bash
cd notification-service
npm install
npm run start:dev
```

#### GraphQL Service
```bash
npm install
npm run dev
```

## 📊 Verificación de Servicios

Una vez levantados todos los servicios, puedes verificar:

1. **GraphQL Playground**: http://localhost:4000
2. **Zone Core API**: http://localhost:8080/api/zones
3. **MS-Clientes API**: http://localhost:8081/api/personas
4. **Notification Service**: http://localhost:3001/notifications
5. **RabbitMQ Management**: http://localhost:15672

## 🎯 Uso del Sistema

### GraphQL Queries y Mutations

#### Emitir un Ticket
```graphql
mutation {
  emitirTicket(
    personaIdentificacion: "1712345678"
    vehiculoPlaca: "ABC-123"
  ) {
    id
    codigoTicket
    fechaIngreso
    estado
    espacioCodigo
    zonaNombre
  }
}
```

#### Cerrar un Ticket
```graphql
mutation {
  cerrarTicket(ticketId: "uuid-del-ticket") {
    codigoTicket
    fechaIngreso
    fechaSalida
    estado
    tiempoEstacionadoMinutos
  }
}
```

#### Consultar Tickets Activos
```graphql
query {
  ticketsActivos {
    id
    codigoTicket
    personaNombre
    vehiculoPlaca
    espacioCodigo
    fechaIngreso
  }
}
```

### REST API Endpoints

#### Zone Core
```bash
# Listar todas las zonas
curl http://localhost:8080/api/zones

# Crear una zona
curl -X POST http://localhost:8080/api/zones \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Zona A",
    "description": "Zona principal",
    "capacity": 50,
    "type": "PUBLIC",
    "isActive": true
  }'

# Listar espacios disponibles
curl http://localhost:8080/api/spaces/available
```

#### MS-Clientes
```bash
# Listar todas las personas
curl http://localhost:8081/api/personas

# Buscar persona por identificación
curl http://localhost:8081/api/personas/identificacion/1712345678

# Buscar vehículo por placa
curl http://localhost:8081/api/vehiculos/placa/ABC-123
```

#### Notification Service
```bash
# Listar todas las notificaciones
curl http://localhost:3001/notifications
```

## 🔍 Monitoreo

### Logs de Docker
```bash
# Ver logs en tiempo real
docker-compose logs -f [nombre-servicio]

# Ver últimas 100 líneas
docker-compose logs --tail=100 [nombre-servicio]
```

### Health Checks
Todos los servicios de base de datos tienen health checks configurados. Docker Compose esperará a que estén listos antes de iniciar los servicios dependientes.

## 🛠️ Troubleshooting

### Puerto ya en uso
```bash
# Verificar qué proceso usa un puerto
netstat -ano | findstr :8080

# En Windows, matar proceso
taskkill /PID [número-pid] /F
```

### Reiniciar un servicio específico
```bash
docker-compose restart zone-core
```

### Reconstruir un servicio
```bash
docker-compose up -d --build zone-core
```

### Ver variables de entorno de un contenedor
```bash
docker-compose exec zone-core env
```

### Acceder a shell de un contenedor
```bash
docker-compose exec zone-core sh
docker-compose exec postgres-zones psql -U postgres -d db_parking_zones
```

### Limpiar todo y empezar de cero
```bash
# Detener y eliminar contenedores, redes e imágenes
docker-compose down --rmi all

# Eliminar también volúmenes
docker-compose down -v --rmi all

# Reconstruir todo
docker-compose up -d --build
```

## 📝 Variables de Entorno

Las variables de entorno se configuran en `docker-compose.yml`. Para desarrollo local, crea archivos `.env` en cada servicio:

### Zone Core `.env`
```env
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/db_parking_zones
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=root
RABBITMQ_HOST=localhost
RABBITMQ_PORT=5672
RABBITMQ_USERNAME=admin
RABBITMQ_PASSWORD=admin
SERVER_PORT=8080
```

### MS-Clientes `.env`
```env
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5433/db_clientes
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=root
RABBITMQ_HOST=localhost
RABBITMQ_PORT=5672
RABBITMQ_USERNAME=admin
RABBITMQ_PASSWORD=admin
SERVER_PORT=8081
```

### GraphQL Service `.env`
```env
DB_HOST=localhost
DB_PORT=5434
DB_USER=postgres
DB_PASSWORD=root
DB_NAME=db_parkin_tickets
ZONE_SERVICE_URL=http://localhost:8080/api
PERSONA_SERVICE_URL=http://localhost:8081/api
PORT=4000
```

### Notification Service `.env`
```env
RABBITMQ_HOST=localhost
RABBITMQ_PORT=5672
RABBITMQ_USERNAME=admin
RABBITMQ_PASSWORD=admin
DB_HOST=localhost
DB_PORT=5435
DB_USERNAME=postgres
DB_PASSWORD=root
DB_NAME=notification_service_db
SERVER_PORT=3001
```

## 🧪 Testing

### Probar RabbitMQ
1. Acceder a Management UI: http://localhost:15672
2. Login: admin/admin
3. Verificar que exista el exchange `notifications_exchange`
4. Verificar que exista la queue `notifications_queue`
5. Crear una zona o persona y verificar que llegue mensaje

### Probar Flujo Completo
```bash
# 1. Crear una zona
curl -X POST http://localhost:8080/api/zones ...

# 2. Crear espacios en la zona
curl -X POST http://localhost:8080/api/spaces ...

# 3. Crear una persona
curl -X POST http://localhost:8081/api/personas/natural ...

# 4. Crear un vehículo
curl -X POST http://localhost:8081/api/vehiculos/auto ...

# 5. Emitir ticket vía GraphQL
# (usar GraphQL Playground en http://localhost:4000)

# 6. Verificar notificaciones
curl http://localhost:3001/notifications
```

## 📚 Tecnologías Utilizadas

- **Backend**: Spring Boot 3.5.7/4.0.0 (Java 21), NestJS, Node.js 22
- **GraphQL**: Apollo Server 4
- **ORM**: TypeORM, JPA/Hibernate
- **Bases de Datos**: PostgreSQL 17.2
- **Mensajería**: RabbitMQ 3.13
- **Contenerización**: Docker, Docker Compose
- **Lenguajes**: Java 21, TypeScript, JavaScript

## 👥 Contribuidores

- Sistema desarrollado para el curso de Aplicaciones Distribuidas
- Universidad: ESPE

## 📄 Licencia

ISC License
