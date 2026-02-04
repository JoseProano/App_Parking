package ec.edu.espe.ms_clientes.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PersonaJuridicaResponseDto extends PersonaResponseDto {
    
    private String razonSocial;
    private String actividadEconomica;
    private String representanteLegal;
    private LocalDate fechaConstitucion;

    @Builder(builderMethodName = "personaJuridicaBuilder")
    public PersonaJuridicaResponseDto(
        UUID id, String nombre, String identificacion, String tipoPersona,
        String telefono, String email, String direccion, Boolean activo,
        LocalDateTime fechaCreacion, String razonSocial, String actividadEconomica,
        String representanteLegal, LocalDate fechaConstitucion
    ) {
        super(id, nombre, identificacion, tipoPersona, telefono, email, direccion, activo, fechaCreacion);
        this.razonSocial = razonSocial;
        this.actividadEconomica = actividadEconomica;
        this.representanteLegal = representanteLegal;
        this.fechaConstitucion = fechaConstitucion;
    }
}
