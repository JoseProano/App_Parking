package ec.edu.espe.ms_clientes.service;

import java.util.List;
import java.util.UUID;

import ec.edu.espe.ms_clientes.dto.request.PersonaJuridicaRequestDto;
import ec.edu.espe.ms_clientes.dto.request.PersonaNaturalRequestDto;
import ec.edu.espe.ms_clientes.dto.response.PersonaResponseDto;

public interface PersonaService {
    //Actua como un proxy entre el controlador y el repositorio
    
    PersonaResponseDto createPersonaNatural(PersonaNaturalRequestDto dto);
    PersonaResponseDto createPersonaJuridica(PersonaJuridicaRequestDto dto);

    PersonaResponseDto updatePersonaNatural(UUID id, PersonaNaturalRequestDto dto);
    PersonaResponseDto updatePersonaJuridica(UUID id, PersonaJuridicaRequestDto dto);

    String deletePersona(UUID id);

    List<PersonaResponseDto> findAllPersona();

    //find all persona by name
    List<PersonaResponseDto> findAllPersonaByName(String name);
    
    // Nuevos métodos requeridos por GraphQL
    PersonaResponseDto findPersonaByIdentificacion(String identificacion);
    PersonaResponseDto findPersonaById(UUID id);

    // Métodos para activar/desactivar personas
    PersonaResponseDto activarPersona(UUID id);
    PersonaResponseDto desactivarPersona(UUID id);
}