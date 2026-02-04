package ec.edu.espe.ms_clientes.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class AutoFamiliarRequestDto extends VehiculoRequestDto {
    
    @NotBlank(message = "El tipo de auto no puede estar vacío")
    @Pattern(
        regexp = "^(SEDAN|HATCHBACK|SUV|PICKUP|COUPE|CONVERTIBLE|MINIVAN|CAMIONETA)$",
        message = "Tipo de auto inválido"
    )
    private String tipo;

    @NotBlank(message = "El tipo de combustible no puede estar vacío")
    @Pattern(
        regexp = "^(GASOLINA|DIESEL|ELECTRICO|HIBRIDO|GAS_NATURAL|GLP)$",
        message = "Tipo de combustible inválido"
    )
    private String combustible;

    @NotNull(message = "El número de puertas no puede estar vacío")
    @Min(value = 2, message = "El auto debe tener al menos 2 puertas")
    @Max(value = 5, message = "El auto debe tener máximo 5 puertas")
    private Integer puertas;

    @NotNull(message = "La capacidad del maletero no puede estar vacía")
    @Min(value = 50, message = "La capacidad del maletero debe ser al menos 50 litros")
    @Max(value = 3000, message = "La capacidad del maletero debe ser máximo 3000 litros")
    private Integer capacidadMaletero;

    @NotNull(message = "El número de ocupantes no puede estar vacío")
    @Min(value = 2, message = "El auto debe tener al menos 2 ocupantes")
    @Max(value = 9, message = "El auto debe tener máximo 9 ocupantes")
    private Integer ocupantes;

}
