package ec.edu.espe.ms_clientes.dto.request;

import java.util.UUID;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class VehiculoRequestDto {
    
    @NotNull(message = "La cilindrada no puede estar vacía")
    @Min(value = 50, message = "La cilindrada mínima es 50cc")
    @Max(value = 8000, message = "La cilindrada máxima es 8000cc")
    private Integer cilindrada;

    @NotBlank(message = "La placa no puede estar vacía")
    @Pattern(regexp = "^[A-Z]{3}-[0-9]{3,4}$", message = "Formato de placa inválido. Ejemplo: ABC-1234")
    @Size(min = 7, max = 8, message = "La placa debe tener 7 u 8 caracteres")
    private String placa;

    @NotBlank(message = "La marca no puede estar vacía")
    @Size(min = 2, max = 50, message = "La marca debe tener entre 2 y 50 caracteres")
    private String marca;

    @NotBlank(message = "El modelo no puede estar vacío")
    @Size(min = 1, max = 50, message = "El modelo debe tener entre 1 y 50 caracteres")
    private String modelo;

    @NotNull(message = "El año de fabricación no puede estar vacío")
    @Min(value = 1900, message = "El año de fabricación debe ser mayor a 1900")
    @Max(value = 2030, message = "El año de fabricación debe ser menor a 2030")
    private Integer anioFabricacion;

    @NotBlank(message = "El color no puede estar vacío")
    @Size(min = 3, max = 30, message = "El color debe tener entre 3 y 30 caracteres")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "El color solo debe contener letras")
    private String color;

    @NotNull(message = "El ID del propietario no puede estar vacío")
    private UUID idPropietario;

}
