package ec.edu.espe.ms_clientes.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ec.edu.espe.ms_clientes.model.Vehiculo;

@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo, UUID> {
    
    List<Vehiculo> findByPropietario_Id(UUID propietarioId);
    
    boolean existsByPlaca(String placa);
    
    Optional<Vehiculo> findByPlaca(String placa);
    
}
