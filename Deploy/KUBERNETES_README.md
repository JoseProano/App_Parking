# Despliegue de Parking System en Kubernetes

## Prerrequisitos

1. **Minikube** instalado y corriendo
2. **kubectl** configurado
3. **Habilitar el addon de Ingress en Minikube:**
   ```bash
   minikube addons enable ingress
   ```

## Orden de Despliegue

Aplicar los archivos YAML en el siguiente orden:

### 1. Crear Namespace
```bash
kubectl apply -f 01namespace.yml
```

### 2. Crear Secrets
```bash
kubectl apply -f 02secrets.yml
```

### 3. Desplegar Bases de Datos PostgreSQL
```bash
kubectl apply -f 03postgres-databases.yml
```

Esperar a que todos los pods de PostgreSQL estén listos:
```bash
kubectl get pods -n parking-system-ns -w
```

### 4. Desplegar RabbitMQ
```bash
kubectl apply -f 04rabbitmq.yml
```

Esperar a que RabbitMQ esté listo:
```bash
kubectl get pods -n parking-system-ns -l app=rabbitmq -w
```

### 5. Desplegar Zone Core Service
```bash
kubectl apply -f 05zone-core.yml
```

### 6. Desplegar MS Clientes
```bash
kubectl apply -f 06ms-clientes.yml
```

### 7. Desplegar Notification Service
```bash
kubectl apply -f 07notification-service.yml
```

### 8. Desplegar Tickets GraphQL
```bash
kubectl apply -f 08tickets-graphql.yml
```

### 9. Crear Ingress
```bash
kubectl apply -f 09ingress.yml
```

## Verificar el Despliegue

### Ver todos los recursos
```bash
kubectl get all -n parking-system-ns
```

### Ver pods y su estado
```bash
kubectl get pods -n parking-system-ns
```

### Ver servicios
```bash
kubectl get svc -n parking-system-ns
```

### Ver ingress
```bash
kubectl get ingress -n parking-system-ns
```

### Ver logs de un pod específico
```bash
# Zone Core
kubectl logs -n parking-system-ns deployment/zone-core

# MS Clientes
kubectl logs -n parking-system-ns deployment/ms-clientes

# Notification Service
kubectl logs -n parking-system-ns deployment/notification-service

# Tickets GraphQL
kubectl logs -n parking-system-ns deployment/tickets-graphql
```

## Configurar DNS Local

### 1. Obtener la IP de Minikube
```bash
minikube ip
```

### 2. Editar el archivo hosts

**En Windows (ejecutar como Administrador):**
```bash
notepad C:\Windows\System32\drivers\etc\hosts
```

**Agregar las siguientes líneas (reemplazar <MINIKUBE_IP> con la IP obtenida):**
```
<MINIKUBE_IP> zones.local
<MINIKUBE_IP> clientes.local
<MINIKUBE_IP> notifications.local
<MINIKUBE_IP> tickets.local
<MINIKUBE_IP> rabbitmq.local
```

Ejemplo:
```
192.168.49.2 zones.local
192.168.49.2 clientes.local
192.168.49.2 notifications.local
192.168.49.2 tickets.local
192.168.49.2 rabbitmq.local
```

## Acceder a los Servicios

Una vez configurado el archivo hosts, acceder a:

- **Zone Core API:** http://zones.local/api/zones
- **MS Clientes API:** http://clientes.local/api/personas
- **Notification Service:** http://notifications.local/notifications
- **Tickets GraphQL:** http://tickets.local/graphql
- **RabbitMQ Management:** http://rabbitmq.local (admin/admin)

## Port-Forward (Alternativa sin Ingress)

Si hay problemas con el Ingress, usar port-forward:

```bash
# Zone Core
kubectl port-forward -n parking-system-ns svc/zone-core 8080:8080

# MS Clientes
kubectl port-forward -n parking-system-ns svc/ms-clientes 8081:8081

# Notification Service
kubectl port-forward -n parking-system-ns svc/notification-service 3001:3001

# Tickets GraphQL
kubectl port-forward -n parking-system-ns svc/tickets-graphql 4000:4000

# RabbitMQ Management
kubectl port-forward -n parking-system-ns svc/rabbitmq 15672:15672
```

Luego acceder localmente:
- Zone Core: http://localhost:8080
- MS Clientes: http://localhost:8081
- Notification Service: http://localhost:3001
- Tickets GraphQL: http://localhost:4000
- RabbitMQ: http://localhost:15672

## Troubleshooting

### Ver estado detallado de un pod
```bash
kubectl describe pod -n parking-system-ns <nombre-pod>
```

### Ver eventos del namespace
```bash
kubectl get events -n parking-system-ns --sort-by='.lastTimestamp'
```

### Reiniciar un deployment
```bash
kubectl rollout restart deployment/<nombre-deployment> -n parking-system-ns
```

### Eliminar y recrear un recurso
```bash
kubectl delete -f <archivo>.yml
kubectl apply -f <archivo>.yml
```

## Limpiar Todo el Despliegue

Para eliminar todos los recursos:

```bash
kubectl delete namespace parking-system-ns
```

O eliminar archivo por archivo en orden inverso:
```bash
kubectl delete -f 09ingress.yml
kubectl delete -f 08tickets-graphql.yml
kubectl delete -f 07notification-service.yml
kubectl delete -f 06ms-clientes.yml
kubectl delete -f 05zone-core.yml
kubectl delete -f 04rabbitmq.yml
kubectl delete -f 03postgres-databases.yml
kubectl delete -f 02secrets.yml
kubectl delete -f 01namespace.yml
```

## Monitoreo

### Dashboard de Kubernetes
```bash
minikube dashboard
```

### Ver recursos en tiempo real
```bash
kubectl get pods -n parking-system-ns -w
```

### Ver uso de recursos
```bash
kubectl top pods -n parking-system-ns
```

## Notas Importantes

- Las bases de datos usan PersistentVolumeClaims (PVC) para persistir datos
- RabbitMQ está expuesto en NodePort 30672 para management UI
- Todos los microservicios usan `imagePullPolicy: IfNotPresent` para usar imágenes locales
- Los health checks están configurados con actuator para Spring Boot y endpoints REST para Node.js
- Credenciales:
  - PostgreSQL: postgres/postgres
  - RabbitMQ: admin/admin
