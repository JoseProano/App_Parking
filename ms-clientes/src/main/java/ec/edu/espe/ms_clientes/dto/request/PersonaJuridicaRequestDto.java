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
public class PersonaJuridicaRequestDto extends PersonaRequestDto {
    
    @NotBlank(message = "La razón social no puede estar vacía")
    @Size(min = 3, max = 200, message = "La razón social debe tener entre 3 y 200 caracteres")
    private String razonSocial;

    @NotBlank(message = "La actividad económica no puede estar vacía")
    @Pattern(
        regexp = "^(COMERCIO|SERVICIOS|INDUSTRIA|AGRICULTURA|CONSTRUCCION|TECNOLOGIA|EDUCACION|SALUD|TRANSPORTE|TURISMO)$",
        message = "Actividad económica inválida"
    )
    private String actividadEconomica;

    @NotBlank(message = "El representante legal no puede estar vacío")
    @Size(min = 5, max = 100, message = "El nombre del representante legal debe tener entre 5 y 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "El representante legal solo debe contener letras")
    private String representanteLegal;

    @NotNull(message = "La fecha de constitución no puede estar vacía")
    @Past(message = "La fecha de constitución debe ser una fecha pasada")
    private LocalDate fechaConstitucion;

}
