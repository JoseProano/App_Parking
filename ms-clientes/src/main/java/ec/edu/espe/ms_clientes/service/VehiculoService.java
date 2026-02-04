package ec.edu.espe.ms_clientes.service;

import java.util.List;
import java.util.UUID;

import ec.edu.espe.ms_clientes.dto.request.AutoFamiliarRequestDto;
import ec.edu.espe.ms_clientes.dto.request.MotoRequestDto;
import ec.edu.espe.ms_clientes.dto.response.VehiculoResponseDto;

public interface VehiculoService {
    
    // Operaciones de creación
    VehiculoResponseDto createAutoFamiliar(AutoFamiliarRequestDto dto);
    VehiculoResponseDto createMoto(MotoRequestDto dto);
    
    // Operaciones de actualización
    VehiculoResponseDto updateAutoFamiliar(UUID id, AutoFamiliarRequestDto dto);
    VehiculoResponseDto updateMoto(UUID id, MotoRequestDto dto);
    
    // Operaciones de eliminación
    String deleteVehiculo(UUID id);
    
    // Operaciones de lectura
    List<VehiculoResponseDto> findAllVehiculos();
    VehiculoResponseDto findVehiculoById(UUID id);
    VehiculoResponseDto findVehiculoByPlaca(String placa);
    List<VehiculoResponseDto> findVehiculosByPropietario(UUID propietarioId);
}
