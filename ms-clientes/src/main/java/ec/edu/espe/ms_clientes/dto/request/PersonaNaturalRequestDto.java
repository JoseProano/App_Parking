package ec.edu.espe.ms_clientes.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PersonaNaturalRequestDto extends PersonaRequestDto {
    
    @NotBlank(message = "El apellido no puede estar vacío")
    @Size(min = 2, max = 50, message = "El apellido debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "El apellido solo debe contener letras y espacios")
    private String apellido;

    @NotBlank(message = "El género no puede estar vacío")
    @Pattern(regexp = "^(MASCULINO|FEMENINO)$", message = "El género debe ser 'MASCULINO' o 'FEMENINO'")
    private String genero;

    @NotNull(message = "La fecha de nacimiento no puede estar vacía")
    @Past(message = "La fecha de nacimiento debe ser una fecha pasada")
    private LocalDate fechaNacimiento;

    @NotBlank(message = "El estado civil no puede estar vacío")
    @Pattern(
        regexp = "^(SOLTERO|CASADO|DIVORCIADO|VIUDO|UNION_LIBRE)$", 
        message = "Estado civil debe ser: SOLTERO, CASADO, DIVORCIADO, VIUDO o UNION_LIBRE"
    )
    private String estadoCivil;

}
