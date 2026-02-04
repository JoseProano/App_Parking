package ec.edu.espe.ms_clientes.messaging;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationEvent {
    private UUID eventId;
    private String entityType;
    private String entityId;
    private String message;
    private String action;
    private String microservice;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime eventTimestamp;

    private Map<String, Object> data;
    private String severity;

    public String getTimestampString() {
        return eventTimestamp != null ? eventTimestamp.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) : 
        LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }
}
