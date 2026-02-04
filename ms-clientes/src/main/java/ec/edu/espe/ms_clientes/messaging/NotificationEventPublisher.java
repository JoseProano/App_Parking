package ec.edu.espe.ms_clientes.messaging;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Map;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationEventPublisher {
    
    private final ApplicationEventPublisher eventPublisher;
    
    private String getServerIp() {
        try {
            return InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            log.warn("Could not determine server IP address", e);
            return "Unknown";
        }
    }

    private String getServerHostname() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            log.warn("Could not determine server hostname", e);
            return "Unknown";
        }
    }
    
    public void publishPersonaCreatedEvent(String personaId, String nombre, String identificacion, String tipoPersona) {
        NotificationEventData event = NotificationEventData.builder()
                .action("CREATE")
                .entityType(tipoPersona)
                .entityId(personaId)
                .entityName(nombre)
                .identificacion(identificacion)
                .data(Map.of(
                    "idPersona", personaId,
                    "nombre", nombre,
                    "identificacion", identificacion,
                    "tipo", tipoPersona,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishPersonaUpdatedEvent(String personaId, String nombre, String identificacion, String tipoPersona) {
        NotificationEventData event = NotificationEventData.builder()
                .action("UPDATE")
                .entityType(tipoPersona)
                .entityId(personaId)
                .entityName(nombre)
                .identificacion(identificacion)
                .data(Map.of(
                    "idPersona", personaId,
                    "nombre", nombre,
                    "identificacion", identificacion,
                    "tipo", tipoPersona,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishPersonaDeletedEvent(String personaId, String nombre, String identificacion, String tipoPersona) {
        NotificationEventData event = NotificationEventData.builder()
                .action("DELETE")
                .entityType(tipoPersona)
                .entityId(personaId)
                .entityName(nombre)
                .identificacion(identificacion)
                .data(Map.of(
                    "idPersona", personaId,
                    "nombre", nombre,
                    "identificacion", identificacion,
                    "tipo", tipoPersona,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishVehiculoCreatedEvent(String vehiculoId, String placa, String descripcion, String tipoVehiculo) {
        NotificationEventData event = NotificationEventData.builder()
                .action("CREATE")
                .entityType(tipoVehiculo)
                .entityId(vehiculoId)
                .entityName(placa)
                .identificacion(placa)
                .data(Map.of(
                    "idVehiculo", vehiculoId,
                    "placa", placa,
                    "descripcion", descripcion,
                    "tipo", tipoVehiculo,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishVehiculoUpdatedEvent(String vehiculoId, String placa, String descripcion, String tipoVehiculo) {
        NotificationEventData event = NotificationEventData.builder()
                .action("UPDATE")
                .entityType(tipoVehiculo)
                .entityId(vehiculoId)
                .entityName(placa)
                .identificacion(placa)
                .data(Map.of(
                    "idVehiculo", vehiculoId,
                    "placa", placa,
                    "descripcion", descripcion,
                    "tipo", tipoVehiculo,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishVehiculoDeletedEvent(String vehiculoId, String placa, String descripcion, String tipoVehiculo) {
        NotificationEventData event = NotificationEventData.builder()
                .action("DELETE")
                .entityType(tipoVehiculo)
                .entityId(vehiculoId)
                .entityName(placa)
                .identificacion(placa)
                .data(Map.of(
                    "idVehiculo", vehiculoId,
                    "placa", placa,
                    "descripcion", descripcion,
                    "tipo", tipoVehiculo,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
}
