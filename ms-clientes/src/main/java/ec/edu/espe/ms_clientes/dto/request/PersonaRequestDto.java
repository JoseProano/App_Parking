package ec.edu.espe.ms_clientes.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class PersonaRequestDto {
    
    @NotBlank(message = "La identificación no puede estar vacía")
    @Size(min = 10, max = 13, message = "La identificación debe tener entre 10 (cédula) y 13 (RUC) caracteres")
    @Pattern(regexp = "^[0-9]+$", message = "La identificación solo debe contener números")
    private String identificacion;
    
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "El nombre solo debe contener letras y espacios")
    private String nombre;

    @NotBlank(message = "El teléfono no puede estar vacío")
    @Pattern(
        regexp = "^(\\+593|0)?[2-9][0-9]{8}$", 
        message = "Formato de teléfono inválido. Ejemplos: 0987654321, +593987654321, 022345678"
    )
    private String telefono;
    
    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "El email debe tener un formato válido")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", message = "Email con formato inválido")
    private String email;
    
    @NotBlank(message = "La dirección no puede estar vacía")
    @Size(min = 5, max = 200, message = "La dirección debe tener entre 5 y 200 caracteres")
    private String direccion;

}
