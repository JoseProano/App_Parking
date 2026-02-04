package ec.edu.espe.zone_core.dto;

import java.util.UUID;

import ec.edu.espe.zone_core.model.SpacesStatus;
import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class SpaceRequestDto {
    private String code;
    private SpacesStatus status;
    private Boolean isReserved;
    private Integer priority;
    private UUID zoneId;
}
