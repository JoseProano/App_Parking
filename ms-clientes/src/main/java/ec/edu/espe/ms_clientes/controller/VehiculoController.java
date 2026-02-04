package ec.edu.espe.ms_clientes.controller;

import lombok.RequiredArgsConstructor;
import ec.edu.espe.ms_clientes.dto.request.AutoFamiliarRequestDto;
import ec.edu.espe.ms_clientes.dto.request.MotoRequestDto;
import ec.edu.espe.ms_clientes.dto.response.DeleteResponseDto;
import ec.edu.espe.ms_clientes.dto.response.VehiculoResponseDto;
import ec.edu.espe.ms_clientes.service.VehiculoService;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vehiculos")
@RequiredArgsConstructor
public class VehiculoController {

    private final VehiculoService vehiculoService;

    // Endpoints de lectura
    @GetMapping
    public ResponseEntity<List<VehiculoResponseDto>> getAllVehiculos() {
        return ResponseEntity.ok(vehiculoService.findAllVehiculos());
    }

    @GetMapping("/{placa}")
    public ResponseEntity<VehiculoResponseDto> getVehiculoByPlaca(@PathVariable String placa) {
        return ResponseEntity.ok(vehiculoService.findVehiculoByPlaca(placa));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<VehiculoResponseDto> getVehiculoById(@PathVariable UUID id) {
        return ResponseEntity.ok(vehiculoService.findVehiculoById(id));
    }

    @GetMapping("/propietario/{propietarioId}")
    public ResponseEntity<List<VehiculoResponseDto>> getVehiculosByPropietario(@PathVariable UUID propietarioId) {
        return ResponseEntity.ok(vehiculoService.findVehiculosByPropietario(propietarioId));
    }

    // Endpoints de creación
    @PostMapping("/auto")
    public ResponseEntity<VehiculoResponseDto> createAutoFamiliar(@Valid @RequestBody AutoFamiliarRequestDto request) {
        return ResponseEntity.ok(vehiculoService.createAutoFamiliar(request));
    }

    @PostMapping("/moto")
    public ResponseEntity<VehiculoResponseDto> createMoto(@Valid @RequestBody MotoRequestDto request) {
        return ResponseEntity.ok(vehiculoService.createMoto(request));
    }

    // Endpoints de actualización
    @PutMapping("/auto/{id}")
    public ResponseEntity<VehiculoResponseDto> updateAutoFamiliar(
            @PathVariable UUID id, 
            @Valid @RequestBody AutoFamiliarRequestDto request) {
        return ResponseEntity.ok(vehiculoService.updateAutoFamiliar(id, request));
    }

    @PutMapping("/moto/{id}")
    public ResponseEntity<VehiculoResponseDto> updateMoto(
            @PathVariable UUID id, 
            @Valid @RequestBody MotoRequestDto request) {
        return ResponseEntity.ok(vehiculoService.updateMoto(id, request));
    }

    // Endpoint de eliminación
    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteResponseDto> deleteVehiculo(@PathVariable UUID id) {
        String vehiculoInfo = vehiculoService.deleteVehiculo(id);
        DeleteResponseDto response = DeleteResponseDto.builder()
                .success(true)
                .message("Vehículo '" + vehiculoInfo + "' eliminado exitosamente")
                .build();
        return ResponseEntity.ok(response);
    }
}
