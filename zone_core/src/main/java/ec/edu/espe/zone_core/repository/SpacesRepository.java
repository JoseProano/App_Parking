package ec.edu.espe.zone_core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import ec.edu.espe.zone_core.model.Spaces;

public interface SpacesRepository extends JpaRepository<Spaces, UUID> {
    List<Spaces> findByZoneId(UUID zoneId);
    List<Spaces> findByZone_Id(UUID zoneId);
    Optional<Spaces> findByCode(String code);
}
