package ec.edu.espe.ms_clientes.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ec.edu.espe.ms_clientes.dto.mapper.VehiculoMapper;
import ec.edu.espe.ms_clientes.dto.request.AutoFamiliarRequestDto;
import ec.edu.espe.ms_clientes.dto.request.MotoRequestDto;
import ec.edu.espe.ms_clientes.dto.response.VehiculoResponseDto;
import ec.edu.espe.ms_clientes.messaging.NotificationEventPublisher;
import ec.edu.espe.ms_clientes.model.AutoFamiliar;
import ec.edu.espe.ms_clientes.model.Moto;
import ec.edu.espe.ms_clientes.model.Vehiculo;
import ec.edu.espe.ms_clientes.repository.VehiculoRepository;
import ec.edu.espe.ms_clientes.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final VehiculoMapper vehiculoMapper;
    private final NotificationEventPublisher notificationEventPublisher;

    @Override
    public VehiculoResponseDto createAutoFamiliar(AutoFamiliarRequestDto dto) {
        log.info("Iniciando creación de auto familiar con placa: {}", dto.getPlaca());
        
        try {
            AutoFamiliar autoFamiliar = vehiculoMapper.toEntity(dto);
            Vehiculo guardado = vehiculoRepository.save(autoFamiliar);
            log.info("Auto familiar creado exitosamente con ID: {}", guardado.getId());
            
            notificationEventPublisher.publishVehiculoCreatedEvent(
                guardado.getId().toString(),
                guardado.getPlaca(),
                dto.getModelo() + " " + dto.getMarca(),
                "AUTO FAMILIAR"
            );
            
            return vehiculoMapper.toAutoFamiliarDto((AutoFamiliar) guardado);
        } catch (Exception e) {
            log.error("Error al crear auto familiar: {}", e.getMessage(), e);
            throw new RuntimeException("Error al crear auto familiar: " + e.getMessage(), e);
        }
    }

    @Override
    public VehiculoResponseDto createMoto(MotoRequestDto dto) {
        log.info("Iniciando creación de moto con placa: {}", dto.getPlaca());
        
        try {
            Moto moto = vehiculoMapper.toEntity(dto);
            Vehiculo guardado = vehiculoRepository.save(moto);
            log.info("Moto creada exitosamente con ID: {}", guardado.getId());
            
            notificationEventPublisher.publishVehiculoCreatedEvent(
                guardado.getId().toString(),
                guardado.getPlaca(),
                dto.getModelo() + " " + dto.getMarca(),
                "MOTO"
            );
            
            return vehiculoMapper.toMotoDto((Moto) guardado);
        } catch (Exception e) {
            log.error("Error al crear moto: {}", e.getMessage(), e);
            throw new RuntimeException("Error al crear moto: " + e.getMessage(), e);
        }
    }

    @Override
    public VehiculoResponseDto updateAutoFamiliar(UUID id, AutoFamiliarRequestDto dto) {
        log.info("Iniciando actualización de auto familiar con ID: {}", id);
        
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehículo no encontrado con id: " + id));

            if (!(vehiculo instanceof AutoFamiliar)) {
                throw new IllegalArgumentException("El vehículo con id " + id + " no es un auto familiar");
            }

            AutoFamiliar autoFamiliar = vehiculoMapper.toEntity(dto);
            autoFamiliar.setId(id);
            autoFamiliar.setFechaCreacion(vehiculo.getFechaCreacion());

            Vehiculo actualizado = vehiculoRepository.save(autoFamiliar);
            log.info("Auto familiar actualizado exitosamente con ID: {}", actualizado.getId());
            
            notificationEventPublisher.publishVehiculoUpdatedEvent(
                actualizado.getId().toString(),
                actualizado.getPlaca(),
                dto.getModelo() + " " + dto.getMarca(),
                "AUTO FAMILIAR"
            );
            
            return vehiculoMapper.toAutoFamiliarDto((AutoFamiliar) actualizado);
        } catch (Exception e) {
            log.error("Error al actualizar auto familiar: {}", e.getMessage(), e);
            throw new RuntimeException("Error al actualizar auto familiar: " + e.getMessage(), e);
        }
    }

    @Override
    public VehiculoResponseDto updateMoto(UUID id, MotoRequestDto dto) {
        log.info("Iniciando actualización de moto con ID: {}", id);
        
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehículo no encontrado con id: " + id));

            if (!(vehiculo instanceof Moto)) {
                throw new IllegalArgumentException("El vehículo con id " + id + " no es una moto");
            }

            Moto moto = vehiculoMapper.toEntity(dto);
            moto.setId(id);
            moto.setFechaCreacion(vehiculo.getFechaCreacion());

            Vehiculo actualizado = vehiculoRepository.save(moto);
            log.info("Moto actualizada exitosamente con ID: {}", actualizado.getId());
            
            notificationEventPublisher.publishVehiculoUpdatedEvent(
                actualizado.getId().toString(),
                actualizado.getPlaca(),
                dto.getModelo() + " " + dto.getMarca(),
                "MOTO"
            );
            
            return vehiculoMapper.toMotoDto((Moto) actualizado);
        } catch (Exception e) {
            log.error("Error al actualizar moto: {}", e.getMessage(), e);
            throw new RuntimeException("Error al actualizar moto: " + e.getMessage(), e);
        }
    }

    @Override
    public String deleteVehiculo(UUID id) {
        log.info("Iniciando eliminación de vehículo con ID: {}", id);
        
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehículo no encontrado con id: " + id));
            
            String placa = vehiculo.getPlaca();
            String descripcion = vehiculo.getMarca() + " " + vehiculo.getModelo();
            String tipoVehiculo = vehiculo instanceof Moto ? "MOTO" : "AUTO FAMILIAR";
            
            vehiculoRepository.deleteById(id);
            log.info("Vehículo eliminado exitosamente con ID: {}", id);
            
            notificationEventPublisher.publishVehiculoDeletedEvent(
                id.toString(),
                placa,
                descripcion,
                tipoVehiculo
            );
            
            return placa + " - " + descripcion;
        } catch (Exception e) {
            log.error("Error al eliminar vehículo: {}", e.getMessage(), e);
            throw new RuntimeException("Error al eliminar vehículo: " + e.getMessage(), e);
        }
    }

    @Override
    public List<VehiculoResponseDto> findAllVehiculos() {
        log.info("Obteniendo lista de todos los vehículos");
        
        try {
            List<VehiculoResponseDto> vehiculos = vehiculoRepository.findAll().stream()
                .map(vehiculoMapper::toDto)
                .collect(Collectors.toList());
            
            log.info("Se encontraron {} vehículos en total", vehiculos.size());
            return vehiculos;
        } catch (Exception e) {
            log.error("Error al obtener lista de vehículos: {}", e.getMessage(), e);
            throw new RuntimeException("Error al obtener lista de vehículos: " + e.getMessage(), e);
        }
    }

    @Override
    public VehiculoResponseDto findVehiculoById(UUID id) {
        log.info("Buscando vehículo por ID: {}", id);
        
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Vehículo no encontrado con ID: {}", id);
                    return new IllegalArgumentException("Vehículo no encontrado con id: " + id);
                });
            
            return vehiculoMapper.toDto(vehiculo);
        } catch (Exception e) {
            log.error("Error al buscar vehículo por ID: {}", e.getMessage(), e);
            throw new RuntimeException("Error al buscar vehículo: " + e.getMessage(), e);
        }
    }

    @Override
    public VehiculoResponseDto findVehiculoByPlaca(String placa) {
        log.info("Buscando vehículo por placa: {}", placa);
        
        try {
            Vehiculo vehiculo = vehiculoRepository.findByPlaca(placa)
                .orElseThrow(() -> {
                    log.error("Vehículo no encontrado con placa: {}", placa);
                    return new IllegalArgumentException("Vehículo no encontrado con placa: " + placa);
                });
            
            return vehiculoMapper.toDto(vehiculo);
        } catch (Exception e) {
            log.error("Error al buscar vehículo por placa: {}", e.getMessage(), e);
            throw new RuntimeException("Error al buscar vehículo: " + e.getMessage(), e);
        }
    }

    @Override
    public List<VehiculoResponseDto> findVehiculosByPropietario(UUID propietarioId) {
        log.info("Buscando vehículos del propietario con ID: {}", propietarioId);
        
        try {
            List<VehiculoResponseDto> vehiculos = vehiculoRepository.findByPropietario_Id(propietarioId).stream()
                .map(vehiculoMapper::toDto)
                .collect(Collectors.toList());
            
            log.info("Se encontraron {} vehículos para el propietario con ID: {}", vehiculos.size(), propietarioId);
            return vehiculos;
        } catch (Exception e) {
            log.error("Error al buscar vehículos del propietario: {}", e.getMessage(), e);
            throw new RuntimeException("Error al buscar vehículos del propietario: " + e.getMessage(), e);
        }
    }
}
