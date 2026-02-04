package ec.edu.espe.zone_core.messaging;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationEventListener {
    
    private final NotificationProducer notificationProducer;
    
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleNotificationEvent(NotificationEventData eventData) {
        log.debug("Transaction committed successfully. Sending notification: {} - {}", 
                  eventData.getAction(), eventData.getEntityId());
        
        notificationProducer.sendNotification(
            eventData.getAction(),
            eventData.getEntityType(),
            eventData.getEntityId(),
            buildMessage(eventData),
            eventData.getData()
        );
    }
    
    private String buildMessage(NotificationEventData eventData) {
        String actionText = switch(eventData.getAction()) {
            case "CREATE" -> "created";
            case "UPDATE" -> "updated";
            case "DELETE" -> "deleted";
            case "UPDATE_STATUS" -> "status updated";
            default -> "modified";
        };
        
        return eventData.getEntityType() + " " + actionText + ": " + eventData.getEntityName() + 
               " (ID: " + eventData.getIdentificacion() + ")";
    }
}
