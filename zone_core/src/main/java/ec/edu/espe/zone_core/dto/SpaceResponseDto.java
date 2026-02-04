package ec.edu.espe.zone_core.dto;

import lombok.Data;

import java.util.UUID;

import ec.edu.espe.zone_core.model.SpacesStatus;
import lombok.Builder;

@Data
@Builder
public class SpaceResponseDto {
    private UUID id;
    private String code;
    private SpacesStatus status;
    private Boolean isReserved;
    private Integer priority;
    private UUID zoneId;
    private String zoneName;
}
