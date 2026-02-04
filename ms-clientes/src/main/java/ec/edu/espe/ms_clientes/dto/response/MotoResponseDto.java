package ec.edu.espe.ms_clientes.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MotoResponseDto extends VehiculoResponseDto {
    
    private String tipo;
    private Boolean tieneCasco;

    @Builder(builderMethodName = "motoBuilder")
    public MotoResponseDto(
        UUID id, Integer cilindrada, String placa, String marca, String modelo,
        Integer anioFabricacion, String color, UUID idPropietario, String nombrePropietario,
        String tipoVehiculo, Boolean activo, LocalDateTime fechaCreacion,
        String tipo, Boolean tieneCasco
    ) {
        super(id, cilindrada, placa, marca, modelo, anioFabricacion, color, 
              idPropietario, nombrePropietario, tipoVehiculo, activo, fechaCreacion);
        this.tipo = tipo;
        this.tieneCasco = tieneCasco;
    }
}
