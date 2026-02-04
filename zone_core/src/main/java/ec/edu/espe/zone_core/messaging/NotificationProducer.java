package ec.edu.espe.zone_core.messaging;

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
    private static final String ENTITY_ZONE = "ENTIDAD ZONA";
    private static final String ENTITY_SPACE = "ENTIDAD ESPACIO";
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
                .microservice("microservice - zones")
                .action(action)
                .entityType(entityType)
                .entityId(entityId)
                .message(message)
                .eventTimestamp(LocalDateTime.now())
                .data(data != null? data: new HashMap<>())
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

    public void sendZoneCreatedNotification(UUID zoneId, String zoneName) {
        Map<String, Object> data = new HashMap<>();
        data.put("idZone", zoneId);
        data.put("name", zoneName);
        data.put("IP", getServerIp());
        data.put("HOSTNAME", getServerHostname());

        sendNotification(ACTION_CREATE, ENTITY_ZONE, zoneId.toString(),
                "Zone created: " + zoneName, data);
    }
        
    public void sendZoneUpdatedNotification(UUID zoneId, String zoneName) {
        Map<String, Object> data = new HashMap<>();
        data.put("idZone", zoneId);
        data.put("name", zoneName);

        sendNotification(ACTION_UPDATE, ENTITY_ZONE, zoneId.toString(),
                "Zone updated: " + zoneName, data);
    }

    public void sendZoneDeletedNotification(UUID zoneId, String zoneName) {
        Map<String, Object> data = new HashMap<>();
        data.put("idZone", zoneId);
        data.put("name", zoneName);

        sendNotification(ACTION_DELETE, ENTITY_ZONE, zoneId.toString(),
                "Zone deleted: " + zoneName, data);
    }

    public void sendSpaceCreatedNotification(UUID spaceId, String spaceName, String zoneName) {
        log.debug("Preparing to send space created notification for spaceId: {}", spaceId);
        Map<String, Object> data = new HashMap<>();
        data.put("idSpace", spaceId);
        data.put("name", spaceName);
        data.put("zoneName", zoneName);

        sendNotification(ACTION_CREATE, ENTITY_SPACE, spaceId.toString(),
                "Space created: " + spaceName, data);
    }

    public void sendSpaceDeletedNotification(UUID spaceId, String spaceName, String zoneName) {
        Map<String, Object> data = new HashMap<>();
        data.put("idSpace", spaceId);
        data.put("name", spaceName);
        data.put("zoneName", zoneName);

        sendNotification(ACTION_DELETE, ENTITY_SPACE, spaceId.toString(),
                "Space deleted: " + spaceName, data);
    }

    public void sendSpaceUpdatedNotification(UUID spaceId, String spaceName, String zoneName) {
        Map<String, Object> data = new HashMap<>();
        data.put("idSpace", spaceId);
        data.put("name", spaceName);
        data.put("zoneName", zoneName);

        sendNotification(ACTION_UPDATE, ENTITY_SPACE, spaceId.toString(),
                "Space updated: " + spaceName, data);
    }
}
