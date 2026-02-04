package ec.edu.espe.ms_clientes.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MotoRequestDto extends VehiculoRequestDto {
    
    @NotBlank(message = "El tipo de moto no puede estar vacío")
    @Pattern(
        regexp = "^(DEPORTIVA|SCOOTER|TOURING|ENDURO|CHOPPER|CRUCERO|NAKED)$",
        message = "Tipo de moto inválido"
    )
    private String tipo;

    @NotNull(message = "Debe indicar si tiene casco")
    private Boolean tieneCasco;

}
