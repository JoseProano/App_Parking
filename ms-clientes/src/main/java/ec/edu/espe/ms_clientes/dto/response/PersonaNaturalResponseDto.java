package ec.edu.espe.ms_clientes.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PersonaNaturalResponseDto extends PersonaResponseDto {
    
    private String apellido;
    private String genero;
    private LocalDate fechaNacimiento;
    private String estadoCivil;

    @Builder(builderMethodName = "personaNaturalBuilder")
    public PersonaNaturalResponseDto(
        UUID id, String nombre, String identificacion, String tipoPersona,
        String telefono, String email, String direccion, Boolean activo, 
        LocalDateTime fechaCreacion, String apellido, String genero, 
        LocalDate fechaNacimiento, String estadoCivil
    ) {
        super(id, nombre, identificacion, tipoPersona, telefono, email, direccion, activo, fechaCreacion);
        this.apellido = apellido;
        this.genero = genero;
        this.fechaNacimiento = fechaNacimiento;
        this.estadoCivil = estadoCivil;
    }
}
