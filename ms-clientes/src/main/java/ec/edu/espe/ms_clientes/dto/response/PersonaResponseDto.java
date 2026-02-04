package ec.edu.espe.ms_clientes.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PersonaResponseDto {

    private UUID id;
    private String nombre; //nombre completo pn - razon social pj
    private String identificacion;
    private String tipoPersona; //pn o pj
    private String telefono;
    private String email;
    private String direccion;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
}
