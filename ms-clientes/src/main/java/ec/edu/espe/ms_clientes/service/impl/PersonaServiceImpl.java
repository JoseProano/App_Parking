package ec.edu.espe.ms_clientes.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ec.edu.espe.ms_clientes.dto.mapper.PersonaMapper;
import ec.edu.espe.ms_clientes.dto.request.PersonaJuridicaRequestDto;
import ec.edu.espe.ms_clientes.dto.request.PersonaNaturalRequestDto;
import ec.edu.espe.ms_clientes.dto.response.PersonaResponseDto;
import ec.edu.espe.ms_clientes.model.Persona;
import ec.edu.espe.ms_clientes.model.PersonaNatural;
import ec.edu.espe.ms_clientes.model.PersonaJuridica;
import ec.edu.espe.ms_clientes.repository.PersonaRepository;
import ec.edu.espe.ms_clientes.service.PersonaService;
import ec.edu.espe.ms_clientes.messaging.NotificationEventPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class PersonaServiceImpl implements PersonaService {

    private final PersonaRepository personaRepository;

    private final PersonaMapper personaMapper;

    private final NotificationEventPublisher notificationEventPublisher;



    @Override
    public PersonaResponseDto createPersonaNatural(PersonaNaturalRequestDto dto) {
        log.info("Iniciando creación de persona natural con identificación: {}", dto.getIdentificacion());
        
        try {
            PersonaNatural personaNatural = personaMapper.toEntity(dto);

            if (!personaNatural.validarIdentificacion()){
                log.error("Validación fallida para cédula: {}", dto.getIdentificacion());
                throw new IllegalArgumentException("La cédula " + dto.getIdentificacion() + " es incorrecta");
            }

            Persona guardado = personaRepository.save(personaNatural);
            log.info("Persona natural creada exitosamente con ID: {}", guardado.getId());
            
            notificationEventPublisher.publishPersonaCreatedEvent(
                guardado.getId().toString(),
                dto.getNombre() + " " + dto.getApellido(),
                dto.getIdentificacion(),
                "PERSONA NATURAL"
            );
            
            return personaMapper.toPersonaNaturalDto((PersonaNatural) guardado);
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al crear persona natural: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al crear persona natural: {}", e.getMessage(), e);
            throw new RuntimeException("Error al crear persona natural: " + e.getMessage(), e);
        }
    }

    @Override
    public PersonaResponseDto createPersonaJuridica(PersonaJuridicaRequestDto dto) {
        log.info("Iniciando creación de persona jurídica con RUC: {}", dto.getIdentificacion());
        
        try {
            PersonaJuridica personaJuridica = personaMapper.toEntity(dto);

            if (!personaJuridica.validarIdentificacion()){
                log.error("Validación fallida para RUC: {}", dto.getIdentificacion());
                throw new IllegalArgumentException("El RUC " + dto.getIdentificacion() + " es incorrecto");
            }

            Persona guardado = personaRepository.save(personaJuridica);
            log.info("Persona jurídica creada exitosamente con ID: {} - Razón Social: {}", 
                    guardado.getId(), dto.getRazonSocial());
            
            notificationEventPublisher.publishPersonaCreatedEvent(
                guardado.getId().toString(),
                dto.getRazonSocial(),
                dto.getIdentificacion(),
                "PERSONA JURIDICA"
            );
            
            return personaMapper.toPersonaJuridicaDto((PersonaJuridica) guardado);
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al crear persona jurídica: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al crear persona jurídica: {}", e.getMessage(), e);
            throw new RuntimeException("Error al crear persona jurídica: " + e.getMessage(), e);
        }
    }

    @Override
    public PersonaResponseDto updatePersonaNatural(UUID id, PersonaNaturalRequestDto dto) {
        log.info("Iniciando actualización de persona natural con ID: {}", id);
        
        try {
            Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Persona no encontrada con ID: {}", id);
                    return new IllegalArgumentException("Persona no encontrada con id: " + id);
                });

            if (!(persona instanceof PersonaNatural)) {
                log.error("La persona con ID {} no es una persona natural, es: {}", 
                         id, persona.getClass().getSimpleName());
                throw new IllegalArgumentException("La persona con id " + id + " no es una persona natural");
            }

            PersonaNatural personaNatural = personaMapper.toEntity(dto);
            personaNatural.setId(id);
            personaNatural.setFechaCreacion(persona.getFechaCreacion());

            if (!personaNatural.validarIdentificacion()){
                log.error("Validación fallida al actualizar cédula: {}", dto.getIdentificacion());
                throw new IllegalArgumentException("La cédula " + dto.getIdentificacion() + " es incorrecta");
            }

            Persona actualizado = personaRepository.save(personaNatural);
            log.info("Persona natural actualizada exitosamente con ID: {}", actualizado.getId());
            
            notificationEventPublisher.publishPersonaUpdatedEvent(
                actualizado.getId().toString(),
                dto.getNombre() + " " + dto.getApellido(),
                dto.getIdentificacion(),
                "PERSONA NATURAL"
            );
            
            return personaMapper.toPersonaNaturalDto((PersonaNatural) actualizado);
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al actualizar persona natural: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al actualizar persona natural con ID {}: {}", id, e.getMessage(), e);
            throw new RuntimeException("Error al actualizar persona natural: " + e.getMessage(), e);
        }
    }

    @Override
    public PersonaResponseDto updatePersonaJuridica(UUID id, PersonaJuridicaRequestDto dto) {
        log.info("Iniciando actualización de persona jurídica con ID: {}", id);
        
        try {
            Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Persona no encontrada con ID: {}", id);
                    return new IllegalArgumentException("Persona no encontrada con id: " + id);
                });

            if (!(persona instanceof PersonaJuridica)) {
                log.error("La persona con ID {} no es una persona jurídica, es: {}", 
                         id, persona.getClass().getSimpleName());
                throw new IllegalArgumentException("La persona con id " + id + " no es una persona jurídica");
            }

            PersonaJuridica personaJuridica = personaMapper.toEntity(dto);
            personaJuridica.setId(id);
            personaJuridica.setFechaCreacion(persona.getFechaCreacion());

            if (!personaJuridica.validarIdentificacion()){
                log.error("Validación fallida al actualizar RUC: {}", dto.getIdentificacion());
                throw new IllegalArgumentException("El RUC " + dto.getIdentificacion() + " es incorrecto");
            }

            Persona actualizado = personaRepository.save(personaJuridica);
            log.info("Persona jurídica actualizada exitosamente con ID: {} - Razón Social: {}", 
                    actualizado.getId(), dto.getRazonSocial());
            
            notificationEventPublisher.publishPersonaUpdatedEvent(
                actualizado.getId().toString(),
                dto.getRazonSocial(),
                dto.getIdentificacion(),
                "PERSONA JURIDICA"
            );
            
            return personaMapper.toPersonaJuridicaDto((PersonaJuridica) actualizado);
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al actualizar persona jurídica: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al actualizar persona jurídica con ID {}: {}", id, e.getMessage(), e);
            throw new RuntimeException("Error al actualizar persona jurídica: " + e.getMessage(), e);
        }
    }

    @Override
    public String deletePersona(UUID id) {
        log.info("Iniciando eliminación de persona con ID: {}", id);
        
        try {
            Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Intento de eliminar persona inexistente con ID: {}", id);
                    return new IllegalArgumentException("Persona no encontrada con id: " + id);
                });
            
            // Guardar datos para la notificación antes de eliminar
            UUID personaId = persona.getId();
            String identificacion = persona.getIdentificacion();
            String nombre = persona.getNombre();
            boolean esPersonaNatural = persona instanceof PersonaNatural;
            
            personaRepository.deleteById(id);
            log.info("Persona eliminada exitosamente con ID: {}", id);
            
            // Enviar notificación según el tipo de persona
            String tipoPersona = esPersonaNatural ? "PERSONA NATURAL" : "PERSONA JURIDICA";
            notificationEventPublisher.publishPersonaDeletedEvent(
                personaId.toString(),
                nombre,
                identificacion,
                tipoPersona
            );
            
            return nombre;
        } catch (IllegalArgumentException e) {
            log.error("Error al eliminar persona: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al eliminar persona con ID {}: {}", id, e.getMessage(), e);
            throw new RuntimeException("Error al eliminar persona: " + e.getMessage(), e);
        }
    }

    @Override
    public List<PersonaResponseDto> findAllPersona() {
        log.info("Obteniendo lista de todas las personas");
        
        try {
            List<PersonaResponseDto> personas = personaRepository.findAll().stream()
                .map(persona -> {
                    if (persona instanceof PersonaNatural) {
                        return personaMapper.toPersonaNaturalDto((PersonaNatural) persona);
                    } else if (persona instanceof PersonaJuridica) {
                        return personaMapper.toPersonaJuridicaDto((PersonaJuridica) persona);
                    }
                    log.error("Tipo de persona desconocido: {}", persona.getClass().getSimpleName());
                    throw new IllegalStateException("Tipo de persona desconocido: " + persona.getClass().getSimpleName());
                })
                .collect(Collectors.toList());
            
            log.info("Se encontraron {} personas en total", personas.size());
            return personas;
        } catch (Exception e) {
            log.error("Error al obtener lista de personas: {}", e.getMessage(), e);
            throw new RuntimeException("Error al obtener lista de personas: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public List<PersonaResponseDto> findAllPersonaByName(String nombre) {
        return personaRepository.findByNombreIgnoreCase(nombre).stream()
                .map(persona -> {
                    if (persona instanceof PersonaNatural) {
                        return personaMapper.toPersonaNaturalDto((PersonaNatural) persona);
                    } else if (persona instanceof PersonaJuridica) {
                        return personaMapper.toPersonaJuridicaDto((PersonaJuridica) persona);
                    }
                    throw new IllegalStateException("Tipo de persona desconocido: " + persona.getClass().getSimpleName());
                })
                .collect(Collectors.toList());
    }

    @Override
    public PersonaResponseDto findPersonaByIdentificacion(String identificacion) {
        log.info("Buscando persona por identificación: {}", identificacion);
        
        try {
            Persona persona = personaRepository.findByIdentificacion(identificacion);
            
            if (persona == null) {
                log.error("Persona no encontrada con identificación: {}", identificacion);
                throw new IllegalArgumentException("Persona no encontrada con identificación: " + identificacion);
            }
            
            if (persona instanceof PersonaNatural) {
                return personaMapper.toPersonaNaturalDto((PersonaNatural) persona);
            } else if (persona instanceof PersonaJuridica) {
                return personaMapper.toPersonaJuridicaDto((PersonaJuridica) persona);
            }
            
            throw new IllegalStateException("Tipo de persona desconocido: " + persona.getClass().getSimpleName());
        } catch (Exception e) {
            log.error("Error al buscar persona por identificación: {}", e.getMessage(), e);
            throw new RuntimeException("Error al buscar persona: " + e.getMessage(), e);
        }
    }

    @Override
    public PersonaResponseDto findPersonaById(UUID id) {
        log.info("Buscando persona por ID: {}", id);
        
        try {
            Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Persona no encontrada con ID: {}", id);
                    return new IllegalArgumentException("Persona no encontrada con id: " + id);
                });
            
            if (persona instanceof PersonaNatural) {
                return personaMapper.toPersonaNaturalDto((PersonaNatural) persona);
            } else if (persona instanceof PersonaJuridica) {
                return personaMapper.toPersonaJuridicaDto((PersonaJuridica) persona);
            }
            
            throw new IllegalStateException("Tipo de persona desconocido: " + persona.getClass().getSimpleName());
        } catch (Exception e) {
            log.error("Error al buscar persona por ID: {}", e.getMessage(), e);
            throw new RuntimeException("Error al buscar persona: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public PersonaResponseDto activarPersona(UUID id) {
        log.info("Activando persona con ID: {}", id);
        
        try {
            Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Persona no encontrada con ID: {}", id);
                    return new IllegalArgumentException("Persona no encontrada con id: " + id);
                });
            
            persona.setActivo(true);
            persona = personaRepository.save(persona);
            log.info("Persona activada exitosamente con ID: {}", id);
            
            if (persona instanceof PersonaNatural) {
                return personaMapper.toPersonaNaturalDto((PersonaNatural) persona);
            } else if (persona instanceof PersonaJuridica) {
                return personaMapper.toPersonaJuridicaDto((PersonaJuridica) persona);
            }
            
            throw new IllegalStateException("Tipo de persona desconocido: " + persona.getClass().getSimpleName());
        } catch (Exception e) {
            log.error("Error al activar persona: {}", e.getMessage(), e);
            throw new RuntimeException("Error al activar persona: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public PersonaResponseDto desactivarPersona(UUID id) {
        log.info("Desactivando persona con ID: {}", id);
        
        try {
            Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Persona no encontrada con ID: {}", id);
                    return new IllegalArgumentException("Persona no encontrada con id: " + id);
                });
            
            persona.setActivo(false);
            persona = personaRepository.save(persona);
            log.info("Persona desactivada exitosamente con ID: {}", id);
            
            if (persona instanceof PersonaNatural) {
                return personaMapper.toPersonaNaturalDto((PersonaNatural) persona);
            } else if (persona instanceof PersonaJuridica) {
                return personaMapper.toPersonaJuridicaDto((PersonaJuridica) persona);
            }
            
            throw new IllegalStateException("Tipo de persona desconocido: " + persona.getClass().getSimpleName());
        } catch (Exception e) {
            log.error("Error al desactivar persona: {}", e.getMessage(), e);
            throw new RuntimeException("Error al desactivar persona: " + e.getMessage(), e);
        }
    }
}