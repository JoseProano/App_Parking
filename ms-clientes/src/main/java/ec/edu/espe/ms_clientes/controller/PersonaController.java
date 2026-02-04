package ec.edu.espe.ms_clientes.controller;

import lombok.RequiredArgsConstructor;
import ec.edu.espe.ms_clientes.dto.request.PersonaJuridicaRequestDto;
import ec.edu.espe.ms_clientes.dto.request.PersonaNaturalRequestDto;
import ec.edu.espe.ms_clientes.dto.response.DeleteResponseDto;
import ec.edu.espe.ms_clientes.dto.response.PersonaResponseDto;
import ec.edu.espe.ms_clientes.service.PersonaService;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/personas")
@RequiredArgsConstructor
public class PersonaController {

    private final PersonaService personaService;

    @GetMapping
    public ResponseEntity<List<PersonaResponseDto>> getAllPersonas() {
        return ResponseEntity.ok(personaService.findAllPersona());
    }

    @GetMapping("/{identificacion}")
    public ResponseEntity<PersonaResponseDto> getPersonaByIdentificacion(@PathVariable String identificacion) {
        return ResponseEntity.ok(personaService.findPersonaByIdentificacion(identificacion));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<PersonaResponseDto> getPersonaById(@PathVariable UUID id) {
        return ResponseEntity.ok(personaService.findPersonaById(id));
    }

    @GetMapping("/buscar/{nombre}")
    public ResponseEntity<List<PersonaResponseDto>> getPersonasByNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(personaService.findAllPersonaByName(nombre));
    }

    @PostMapping("/natural")
    public ResponseEntity<PersonaResponseDto> createPersonaNatural(@Valid @RequestBody PersonaNaturalRequestDto request) {
        return ResponseEntity.ok(personaService.createPersonaNatural(request));
    }

    @PostMapping("/juridica")
    public ResponseEntity<PersonaResponseDto> createPersonaJuridica(@Valid @RequestBody PersonaJuridicaRequestDto request) {
        return ResponseEntity.ok(personaService.createPersonaJuridica(request));
    }

    @PutMapping("/natural/{id}")
    public ResponseEntity<PersonaResponseDto> updatePersonaNatural(
            @PathVariable UUID id, 
            @Valid @RequestBody PersonaNaturalRequestDto request) {
        return ResponseEntity.ok(personaService.updatePersonaNatural(id, request));
    }

    @PutMapping("/juridica/{id}")
    public ResponseEntity<PersonaResponseDto> updatePersonaJuridica(
            @PathVariable UUID id, 
            @Valid @RequestBody PersonaJuridicaRequestDto request) {
        return ResponseEntity.ok(personaService.updatePersonaJuridica(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteResponseDto> deletePersona(@PathVariable UUID id) {
        String personaNombre = personaService.deletePersona(id);
        DeleteResponseDto response = DeleteResponseDto.builder()
                .success(true)
                .message("Persona '" + personaNombre + "' eliminada exitosamente")
                .build();
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/activar")
    public ResponseEntity<PersonaResponseDto> activarPersona(@PathVariable UUID id) {
        return ResponseEntity.ok(personaService.activarPersona(id));
    }

    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<PersonaResponseDto> desactivarPersona(@PathVariable UUID id) {
        return ResponseEntity.ok(personaService.desactivarPersona(id));
    }
}
