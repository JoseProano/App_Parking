package ec.edu.espe.ms_clientes.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VehiculoResponseDto {
    
    private UUID id;
    private Integer cilindrada;
    private String placa;
    private String marca;
    private String modelo;
    private Integer anioFabricacion;
    private String color;
    private UUID idPropietario;
    private String nombrePropietario;
    private String tipoVehiculo;
    private Boolean activo;
    private LocalDateTime fechaCreacion;

}
