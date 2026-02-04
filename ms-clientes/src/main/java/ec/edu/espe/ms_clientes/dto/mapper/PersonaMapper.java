package ec.edu.espe.ms_clientes.dto.mapper;

import org.springframework.stereotype.Component;

import ec.edu.espe.ms_clientes.dto.request.PersonaJuridicaRequestDto;
import ec.edu.espe.ms_clientes.dto.request.PersonaNaturalRequestDto;
import ec.edu.espe.ms_clientes.dto.response.PersonaJuridicaResponseDto;
import ec.edu.espe.ms_clientes.dto.response.PersonaNaturalResponseDto;
import ec.edu.espe.ms_clientes.dto.response.PersonaResponseDto;
import ec.edu.espe.ms_clientes.model.ActividadEconomica;
import ec.edu.espe.ms_clientes.model.Genero;
import ec.edu.espe.ms_clientes.model.Persona;
import ec.edu.espe.ms_clientes.model.PersonaJuridica;
import ec.edu.espe.ms_clientes.model.PersonaNatural;

@Component
public class PersonaMapper {

    public PersonaNatural toEntity(PersonaNaturalRequestDto dto) {
        if (dto == null) {
            return null;
        }

        return PersonaNatural.builder()
                .identificacion(dto.getIdentificacion())
                .nombre(dto.getNombre())
                .telefono(dto.getTelefono())
                .email(dto.getEmail())
                .direccion(dto.getDireccion())
                .apellido(dto.getApellido())
                .genero(convertirStringAGenero(dto.getGenero()))
                .fechaNacimiento(dto.getFechaNacimiento())
                .estadoCivil(dto.getEstadoCivil())
                .activo(true)
                .build();
    }

    public PersonaJuridica toEntity(PersonaJuridicaRequestDto dto) {
        if (dto == null) {
            return null;
        }

        return PersonaJuridica.builder()
                .identificacion(dto.getIdentificacion())
                .nombre(dto.getNombre())
                .telefono(dto.getTelefono())
                .email(dto.getEmail())
                .direccion(dto.getDireccion())
                .razonSocial(dto.getRazonSocial())
                .actividadEconomica(convertirStringAActividadEconomica(dto.getActividadEconomica()))
                .representanteLegal(dto.getRepresentanteLegal())
                .fechaConstitucion(dto.getFechaConstitucion())
                .activo(true)
                .build();
    }

    public PersonaResponseDto toDto(Persona persona) {
        if (persona == null) {
            return null;
        }

        if (persona instanceof PersonaNatural) {
            return toPersonaNaturalDto((PersonaNatural) persona);
        } else if (persona instanceof PersonaJuridica) {
            return toPersonaJuridicaDto((PersonaJuridica) persona);
        }

        return PersonaResponseDto.builder()
                .id(persona.getId())
                .identificacion(persona.getIdentificacion())
                .nombre(persona.getNombre())
                .telefono(persona.getTelefono())
                .email(persona.getEmail())
                .direccion(persona.getDireccion())
                .activo(persona.getActivo())
                .fechaCreacion(persona.getFechaCreacion())
                .tipoPersona(determinarTipoPersona(persona))
                .build();
    }

    public PersonaNaturalResponseDto toPersonaNaturalDto(PersonaNatural persona) {
        if (persona == null) {
            return null;
        }

        return PersonaNaturalResponseDto.personaNaturalBuilder()
                .id(persona.getId())
                .identificacion(persona.getIdentificacion())
                .nombre(persona.getNombre() + " " + persona.getApellido())
                .telefono(persona.getTelefono())
                .email(persona.getEmail())
                .direccion(persona.getDireccion())
                .activo(persona.getActivo())
                .fechaCreacion(persona.getFechaCreacion())
                .tipoPersona("Persona Natural")
                .apellido(persona.getApellido())
                .genero(persona.getGenero() != null ? persona.getGenero().name() : null)
                .fechaNacimiento(persona.getFechaNacimiento())
                .estadoCivil(persona.getEstadoCivil())
                .build();
    }

    public PersonaJuridicaResponseDto toPersonaJuridicaDto(PersonaJuridica persona) {
        if (persona == null) {
            return null;
        }

        return PersonaJuridicaResponseDto.personaJuridicaBuilder()
                .id(persona.getId())
                .identificacion(persona.getIdentificacion())
                .nombre(persona.getRazonSocial())
                .telefono(persona.getTelefono())
                .email(persona.getEmail())
                .direccion(persona.getDireccion())
                .activo(persona.getActivo())
                .fechaCreacion(persona.getFechaCreacion())
                .tipoPersona("Persona Jurídica")
                .razonSocial(persona.getRazonSocial())
                .actividadEconomica(persona.getActividadEconomica() != null ? 
                    persona.getActividadEconomica().name() : null)
                .representanteLegal(persona.getRepresentanteLegal())
                .fechaConstitucion(persona.getFechaConstitucion())
                .build();
    }

    private String determinarTipoPersona(Persona p) {
        if (p instanceof PersonaNatural) {
            return "Persona Natural";
        } else if (p instanceof PersonaJuridica) {
            return "Persona Jurídica";
        }
        return "Desconocido";
    }

    private Genero convertirStringAGenero(String genero) {
        if (genero == null || genero.trim().isEmpty()) {
            return null;
        }
        try {
            return Genero.valueOf(genero.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Género inválido: " + genero);
        }
    }

    private ActividadEconomica convertirStringAActividadEconomica(String actividad) {
        if (actividad == null || actividad.trim().isEmpty()) {
            return null;
        }
        try {
            return ActividadEconomica.valueOf(actividad.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Actividad económica inválida: " + actividad);
        }
    }

}
