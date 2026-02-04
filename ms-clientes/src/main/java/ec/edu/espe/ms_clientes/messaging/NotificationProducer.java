package ec.edu.espe.ms_clientes.messaging;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    private static final String ACTION_CREATE = "CREATE";
    private static final String ACTION_UPDATE = "UPDATE";
    private static final String ACTION_DELETE = "DELETE";
    private static final String ENTITY_PERSONA_NATURAL = "PERSONA NATURAL";
    private static final String ENTITY_PERSONA_JURIDICA = "PERSONA JURIDICA";
    private static final String ENTITY_VEHICULO = "VEHICULO";
    private static final String SEVERITY_INFO = "INFO";
    private static final String SEVERITY_WARN = "WARN";
    private static final String SEVERITY_ERROR = "ERROR";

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

    public void sendNotification(String action, String entityType, String entityId, String message, Map<String, Object> data) {
        NotificationEvent event = NotificationEvent.builder()
                .eventId(UUID.randomUUID())
                .microservice("microservice - clientes")
                .action(action)
                .entityType(entityType)
                .entityId(entityId)
                .message(message)
                .eventTimestamp(LocalDateTime.now())
                .data(data != null ? data : new HashMap<>())
                .severity(SEVERITY_INFO)
                .build();

        try {
            log.debug("Sending notification: {}", event);
            rabbitTemplate.convertAndSend("notifications_exchange", "notifications_routingKey", event);
            log.info("Notification sent successfully: {} - {}", event.getAction(), event.getEntityId());
        } catch (Exception e) {
            log.error("Failed to send notification: {} - {}", event.getAction(), event.getEntityId(), e);
        }
    }

    public void sendPersonaNaturalCreatedNotification(UUID personaId, String identificacion, String nombre) {
        Map<String, Object> data = new HashMap<>();
        data.put("idPersona", personaId);
        data.put("identificacion", identificacion);
        data.put("nombre", nombre);
        data.put("IP", getServerIp());
        data.put("HOSTNAME", getServerHostname());

        sendNotification(ACTION_CREATE, ENTITY_PERSONA_NATURAL, personaId.toString(),
                "Persona Natural created: " + nombre, data);
    }

    public void sendPersonaNaturalUpdatedNotification(UUID personaId, String identificacion, String nombre) {
        Map<String, Object> data = new HashMap<>();
        data.put("idPersona", personaId);
        data.put("identificacion", identificacion);
        data.put("nombre", nombre);

        sendNotification(ACTION_UPDATE, ENTITY_PERSONA_NATURAL, personaId.toString(),
                "Persona Natural updated: " + nombre, data);
    }

    public void sendPersonaNaturalDeletedNotification(UUID personaId, String identificacion, String nombre) {
        Map<String, Object> data = new HashMap<>();
        data.put("idPersona", personaId);
        data.put("identificacion", identificacion);
        data.put("nombre", nombre);

        sendNotification(ACTION_DELETE, ENTITY_PERSONA_NATURAL, personaId.toString(),
                "Persona Natural deleted: " + nombre, data);
    }

    public void sendPersonaJuridicaCreatedNotification(UUID personaId, String identificacion, String razonSocial) {
        Map<String, Object> data = new HashMap<>();
        data.put("idPersona", personaId);
        data.put("identificacion", identificacion);
        data.put("razonSocial", razonSocial);
        data.put("IP", getServerIp());
        data.put("HOSTNAME", getServerHostname());

        sendNotification(ACTION_CREATE, ENTITY_PERSONA_JURIDICA, personaId.toString(),
                "Persona Juridica created: " + razonSocial, data);
    }

    public void sendPersonaJuridicaUpdatedNotification(UUID personaId, String identificacion, String razonSocial) {
        Map<String, Object> data = new HashMap<>();
        data.put("idPersona", personaId);
        data.put("identificacion", identificacion);
        data.put("razonSocial", razonSocial);

        sendNotification(ACTION_UPDATE, ENTITY_PERSONA_JURIDICA, personaId.toString(),
                "Persona Juridica updated: " + razonSocial, data);
    }

    public void sendPersonaJuridicaDeletedNotification(UUID personaId, String identificacion, String razonSocial) {
        Map<String, Object> data = new HashMap<>();
        data.put("idPersona", personaId);
        data.put("identificacion", identificacion);
        data.put("razonSocial", razonSocial);

        sendNotification(ACTION_DELETE, ENTITY_PERSONA_JURIDICA, personaId.toString(),
                "Persona Juridica deleted: " + razonSocial, data);
    }

    public void sendVehiculoCreatedNotification(UUID vehiculoId, String placa, String tipo) {
        Map<String, Object> data = new HashMap<>();
        data.put("idVehiculo", vehiculoId);
        data.put("placa", placa);
        data.put("tipo", tipo);
        data.put("IP", getServerIp());
        data.put("HOSTNAME", getServerHostname());

        sendNotification(ACTION_CREATE, ENTITY_VEHICULO, vehiculoId.toString(),
                "Vehiculo created: " + placa, data);
    }

    public void sendVehiculoUpdatedNotification(UUID vehiculoId, String placa, String tipo) {
        Map<String, Object> data = new HashMap<>();
        data.put("idVehiculo", vehiculoId);
        data.put("placa", placa);
        data.put("tipo", tipo);

        sendNotification(ACTION_UPDATE, ENTITY_VEHICULO, vehiculoId.toString(),
                "Vehiculo updated: " + placa, data);
    }

    public void sendVehiculoDeletedNotification(UUID vehiculoId, String placa, String tipo) {
        Map<String, Object> data = new HashMap<>();
        data.put("idVehiculo", vehiculoId);
        data.put("placa", placa);
        data.put("tipo", tipo);

        sendNotification(ACTION_DELETE, ENTITY_VEHICULO, vehiculoId.toString(),
                "Vehiculo deleted: " + placa, data);
    }
}
