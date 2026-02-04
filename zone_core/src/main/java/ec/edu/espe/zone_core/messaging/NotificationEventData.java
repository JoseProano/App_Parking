package ec.edu.espe.zone_core.messaging;

import java.util.Map;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NotificationEventData {
    private String action;
    private String entityType;
    private String entityId;
    private String entityName;
    private String identificacion;
    private Map<String, Object> data;
}
