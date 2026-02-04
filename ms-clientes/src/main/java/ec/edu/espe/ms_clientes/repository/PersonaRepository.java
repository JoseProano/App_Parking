package ec.edu.espe.ms_clientes.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import ec.edu.espe.ms_clientes.model.Persona;
import ec.edu.espe.ms_clientes.model.PersonaNatural;
import ec.edu.espe.ms_clientes.model.PersonaJuridica;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, UUID> {
    
    boolean existsByIdentificacion(String identificacion);
    
    boolean existsByEmail(String email);

    // Find all natural persons usando TYPE() para herencia
    @Query("SELECT p FROM Persona p WHERE TYPE(p) = PersonaNatural")
    List<PersonaNatural> findAllNaturalPersons();

    // Find all juridical persons usando TYPE() para herencia
    @Query("SELECT p FROM Persona p WHERE TYPE(p) = PersonaJuridica")
    List<PersonaJuridica> findAllJuridicalPersons();

    @Query("SELECT p FROM Persona p WHERE p.identificacion = ?1 OR p.email = ?2")
    Persona findByIdentificacionOrEmail(String identificacion, String email);
    
    // Nuevos métodos para GraphQL
    Persona findByIdentificacion(String identificacion);

    // Buscar todas las personas por su nombre sin importar el case
    @Query("SELECT p FROM Persona p WHERE LOWER(p.nombre) LIKE LOWER(CONCAT('%', ?1, '%'))")
    List<Persona> findByNombreIgnoreCase(String nombre);
    
}
