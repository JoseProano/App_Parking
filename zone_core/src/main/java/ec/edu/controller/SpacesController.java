package ec.edu.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ec.edu.espe.zone_core.dto.SpaceRequestDto;
import ec.edu.espe.zone_core.dto.SpaceResponseDto;
import ec.edu.espe.zone_core.service.SpacesServices;

@RestController
@RequestMapping("/api/spaces")
@CrossOrigin(origins = "*")
public class SpacesController {

    @Autowired
    private SpacesServices spacesServices;

    @PostMapping
    public ResponseEntity<SpaceResponseDto> createSpace(@RequestBody SpaceRequestDto dto) {
        SpaceResponseDto response = spacesServices.createSpace(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SpaceResponseDto> updateSpace(@PathVariable UUID id, @RequestBody SpaceRequestDto dto) {
        SpaceResponseDto response = spacesServices.updateSpace(id, dto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSpace(@PathVariable UUID id) {
        String message = spacesServices.deleteSpace(id);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<SpaceResponseDto>> getAllSpaces() {
        List<SpaceResponseDto> spaces = spacesServices.getAllSpaces();
        return new ResponseEntity<>(spaces, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SpaceResponseDto> getSpaceById(@PathVariable UUID id) {
        SpaceResponseDto response = spacesServices.getSpaceById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<List<SpaceResponseDto>> getSpacesByZone(@PathVariable UUID zoneId) {
        List<SpaceResponseDto> spaces = spacesServices.getSpacesByZone(zoneId);
        return new ResponseEntity<>(spaces, HttpStatus.OK);
    }

    @GetMapping("/available")
    public ResponseEntity<List<SpaceResponseDto>> getAvailableSpaces() {
        List<SpaceResponseDto> spaces = spacesServices.getAvailableSpaces();
        return new ResponseEntity<>(spaces, HttpStatus.OK);
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<SpaceResponseDto> getSpaceByCode(@PathVariable String code) {
        SpaceResponseDto response = spacesServices.getSpaceByCode(code);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<SpaceResponseDto> updateSpaceStatus(@PathVariable UUID id, @RequestParam String status) {
        SpaceResponseDto response = spacesServices.updateSpaceStatus(id, status);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
