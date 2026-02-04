package ec.edu.espe.zone_core.dto;

import java.util.UUID;

import ec.edu.espe.zone_core.model.ZoneType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ZoneResponseDto {
    private UUID id;
    private String name;
    private String description;
    private Integer capacity;
    private ZoneType type;
    private Boolean isActive;
}
