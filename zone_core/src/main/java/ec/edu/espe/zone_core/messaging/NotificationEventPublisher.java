package ec.edu.espe.zone_core.messaging;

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
    
    public void publishZoneCreatedEvent(String zoneId, String zoneName, String zoneCode) {
        NotificationEventData event = NotificationEventData.builder()
                .action("CREATE")
                .entityType("ZONE")
                .entityId(zoneId)
                .entityName(zoneName)
                .identificacion(zoneCode)
                .data(Map.of(
                    "idZone", zoneId,
                    "nombre", zoneName,
                    "codigo", zoneCode,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishZoneUpdatedEvent(String zoneId, String zoneName, String zoneCode) {
        NotificationEventData event = NotificationEventData.builder()
                .action("UPDATE")
                .entityType("ZONE")
                .entityId(zoneId)
                .entityName(zoneName)
                .identificacion(zoneCode)
                .data(Map.of(
                    "idZone", zoneId,
                    "nombre", zoneName,
                    "codigo", zoneCode,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishZoneDeletedEvent(String zoneId, String zoneName, String zoneCode) {
        NotificationEventData event = NotificationEventData.builder()
                .action("DELETE")
                .entityType("ZONE")
                .entityId(zoneId)
                .entityName(zoneName)
                .identificacion(zoneCode)
                .data(Map.of(
                    "idZone", zoneId,
                    "nombre", zoneName,
                    "codigo", zoneCode,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishSpaceCreatedEvent(String spaceId, String spaceCode, String zoneId) {
        NotificationEventData event = NotificationEventData.builder()
                .action("CREATE")
                .entityType("SPACE")
                .entityId(spaceId)
                .entityName(spaceCode)
                .identificacion(spaceCode)
                .data(Map.of(
                    "idSpace", spaceId,
                    "codigo", spaceCode,
                    "idZone", zoneId,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishSpaceUpdatedEvent(String spaceId, String spaceCode, String zoneId) {
        NotificationEventData event = NotificationEventData.builder()
                .action("UPDATE")
                .entityType("SPACE")
                .entityId(spaceId)
                .entityName(spaceCode)
                .identificacion(spaceCode)
                .data(Map.of(
                    "idSpace", spaceId,
                    "codigo", spaceCode,
                    "idZone", zoneId,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishSpaceDeletedEvent(String spaceId, String spaceCode, String zoneId) {
        NotificationEventData event = NotificationEventData.builder()
                .action("DELETE")
                .entityType("SPACE")
                .entityId(spaceId)
                .entityName(spaceCode)
                .identificacion(spaceCode)
                .data(Map.of(
                    "idSpace", spaceId,
                    "codigo", spaceCode,
                    "idZone", zoneId,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
    
    public void publishSpaceStatusUpdatedEvent(String spaceId, String spaceCode, String status) {
        NotificationEventData event = NotificationEventData.builder()
                .action("UPDATE_STATUS")
                .entityType("SPACE")
                .entityId(spaceId)
                .entityName(spaceCode)
                .identificacion(spaceCode)
                .data(Map.of(
                    "idSpace", spaceId,
                    "codigo", spaceCode,
                    "status", status,
                    "IP", getServerIp(),
                    "HOSTNAME", getServerHostname()
                ))
                .build();
        eventPublisher.publishEvent(event);
    }
}
