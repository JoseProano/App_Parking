package ec.edu.espe.zone_core.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ec.edu.espe.zone_core.model.Zone;

import java.util.UUID;

public interface ZoneRepository extends JpaRepository<Zone, UUID> {

   
}
