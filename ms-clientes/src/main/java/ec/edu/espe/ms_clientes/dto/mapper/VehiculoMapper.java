package ec.edu.espe.ms_clientes.dto.mapper;

import org.springframework.stereotype.Component;

import ec.edu.espe.ms_clientes.dto.request.AutoFamiliarRequestDto;
import ec.edu.espe.ms_clientes.dto.request.MotoRequestDto;
import ec.edu.espe.ms_clientes.dto.response.AutoFamiliarResponseDto;
import ec.edu.espe.ms_clientes.dto.response.MotoResponseDto;
import ec.edu.espe.ms_clientes.dto.response.VehiculoResponseDto;
import ec.edu.espe.ms_clientes.model.AutoFamiliar;
import ec.edu.espe.ms_clientes.model.Moto;
import ec.edu.espe.ms_clientes.model.Persona;
import ec.edu.espe.ms_clientes.model.TipoAuto;
import ec.edu.espe.ms_clientes.model.TipoCombustible;
import ec.edu.espe.ms_clientes.model.TipoMoto;
import ec.edu.espe.ms_clientes.model.Vehiculo;
import ec.edu.espe.ms_clientes.repository.PersonaRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class VehiculoMapper {

    private final PersonaRepository personaRepository;

    public Moto toEntity(MotoRequestDto dto) {
        if (dto == null) {
            return null;
        }

        Persona propietario = personaRepository.findById(dto.getIdPropietario())
                .orElseThrow(() -> new RuntimeException("Propietario no encontrado con id: " + dto.getIdPropietario()));

        return Moto.builder()
                .cilindrada(dto.getCilindrada())
                .placa(dto.getPlaca())
                .marca(dto.getMarca())
                .modelo(dto.getModelo())
                .anioFabricacion(dto.getAnioFabricacion())
                .color(dto.getColor())
                .propietario(propietario)
                .tipo(convertirStringATipoMoto(dto.getTipo()))
                .tieneCasco(dto.getTieneCasco())
                .activo(true)
                .build();
    }

    public AutoFamiliar toEntity(AutoFamiliarRequestDto dto) {
        if (dto == null) {
            return null;
        }

        Persona propietario = personaRepository.findById(dto.getIdPropietario())
                .orElseThrow(() -> new RuntimeException("Propietario no encontrado con id: " + dto.getIdPropietario()));

        return AutoFamiliar.builder()
                .cilindrada(dto.getCilindrada())
                .placa(dto.getPlaca())
                .marca(dto.getMarca())
                .modelo(dto.getModelo())
                .anioFabricacion(dto.getAnioFabricacion())
                .color(dto.getColor())
                .propietario(propietario)
                .tipo(convertirStringATipoAuto(dto.getTipo()))
                .combustible(convertirStringATipoCombustible(dto.getCombustible()))
                .puertas(dto.getPuertas())
                .capacidadMaletero(dto.getCapacidadMaletero())
                .ocupantes(dto.getOcupantes())
                .activo(true)
                .build();
    }

    public VehiculoResponseDto toDto(Vehiculo vehiculo) {
        if (vehiculo == null) {
            return null;
        }

        if (vehiculo instanceof Moto) {
            return toMotoDto((Moto) vehiculo);
        } else if (vehiculo instanceof AutoFamiliar) {
            return toAutoFamiliarDto((AutoFamiliar) vehiculo);
        }

        String nombrePropietario = obtenerNombrePropietario(vehiculo.getPropietario());

        return VehiculoResponseDto.builder()
                .id(vehiculo.getId())
                .cilindrada(vehiculo.getCilindrada())
                .placa(vehiculo.getPlaca())
                .marca(vehiculo.getMarca())
                .modelo(vehiculo.getModelo())
                .anioFabricacion(vehiculo.getAnioFabricacion())
                .color(vehiculo.getColor())
                .idPropietario(vehiculo.getPropietario().getId())
                .nombrePropietario(nombrePropietario)
                .tipoVehiculo(determinarTipoVehiculo(vehiculo))
                .activo(vehiculo.getActivo())
                .fechaCreacion(vehiculo.getFechaCreacion())
                .build();
    }

    public MotoResponseDto toMotoDto(Moto moto) {
        if (moto == null) {
            return null;
        }

        String nombrePropietario = obtenerNombrePropietario(moto.getPropietario());

        return MotoResponseDto.motoBuilder()
                .id(moto.getId())
                .cilindrada(moto.getCilindrada())
                .placa(moto.getPlaca())
                .marca(moto.getMarca())
                .modelo(moto.getModelo())
                .anioFabricacion(moto.getAnioFabricacion())
                .color(moto.getColor())
                .idPropietario(moto.getPropietario().getId())
                .nombrePropietario(nombrePropietario)
                .tipoVehiculo("Moto")
                .activo(moto.getActivo())
                .fechaCreacion(moto.getFechaCreacion())
                .tipo(moto.getTipo() != null ? moto.getTipo().name() : null)
                .tieneCasco(moto.getTieneCasco())
                .build();
    }

    public AutoFamiliarResponseDto toAutoFamiliarDto(AutoFamiliar auto) {
        if (auto == null) {
            return null;
        }

        String nombrePropietario = obtenerNombrePropietario(auto.getPropietario());

        return AutoFamiliarResponseDto.autoFamiliarBuilder()
                .id(auto.getId())
                .cilindrada(auto.getCilindrada())
                .placa(auto.getPlaca())
                .marca(auto.getMarca())
                .modelo(auto.getModelo())
                .anioFabricacion(auto.getAnioFabricacion())
                .color(auto.getColor())
                .idPropietario(auto.getPropietario().getId())
                .nombrePropietario(nombrePropietario)
                .tipoVehiculo("Auto Familiar")
                .activo(auto.getActivo())
                .fechaCreacion(auto.getFechaCreacion())
                .tipo(auto.getTipo() != null ? auto.getTipo().name() : null)
                .combustible(auto.getCombustible() != null ? auto.getCombustible().name() : null)
                .puertas(auto.getPuertas())
                .capacidadMaletero(auto.getCapacidadMaletero())
                .ocupantes(auto.getOcupantes())
                .build();
    }

    private String determinarTipoVehiculo(Vehiculo v) {
        if (v instanceof Moto) {
            return "Moto";
        } else if (v instanceof AutoFamiliar) {
            return "Auto Familiar";
        }
        return "Vehículo";
    }

    private String obtenerNombrePropietario(Persona propietario) {
        if (propietario == null) {
            return "Desconocido";
        }
        return propietario.getNombre();
    }

    private TipoMoto convertirStringATipoMoto(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            return null;
        }
        try {
            return TipoMoto.valueOf(tipo.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de moto inválido: " + tipo);
        }
    }

    private TipoAuto convertirStringATipoAuto(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            return null;
        }
        try {
            return TipoAuto.valueOf(tipo.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de auto inválido: " + tipo);
        }
    }

    private TipoCombustible convertirStringATipoCombustible(String combustible) {
        if (combustible == null || combustible.trim().isEmpty()) {
            return null;
        }
        try {
            return TipoCombustible.valueOf(combustible.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de combustible inválido: " + combustible);
        }
    }

}
