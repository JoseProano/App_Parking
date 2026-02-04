package ec.edu.espe.ms_clientes.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class AutoFamiliarResponseDto extends VehiculoResponseDto {
    
    private String tipo;
    private String combustible;
    private Integer puertas;
    private Integer capacidadMaletero;
    private Integer ocupantes;

    @Builder(builderMethodName = "autoFamiliarBuilder")
    public AutoFamiliarResponseDto(
        UUID id, Integer cilindrada, String placa, String marca, String modelo,
        Integer anioFabricacion, String color, UUID idPropietario, String nombrePropietario,
        String tipoVehiculo, Boolean activo, LocalDateTime fechaCreacion,
        String tipo, String combustible, Integer puertas, Integer capacidadMaletero, Integer ocupantes
    ) {
        super(id, cilindrada, placa, marca, modelo, anioFabricacion, color,
              idPropietario, nombrePropietario, tipoVehiculo, activo, fechaCreacion);
        this.tipo = tipo;
        this.combustible = combustible;
        this.puertas = puertas;
        this.capacidadMaletero = capacidadMaletero;
        this.ocupantes = ocupantes;
    }
}
