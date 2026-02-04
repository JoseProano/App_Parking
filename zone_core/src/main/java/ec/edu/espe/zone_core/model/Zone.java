package ec.edu.espe.zone_core.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "zonas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Zone {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id; //significa que es unico

    @Column(name = "nombre", nullable = false, length = 25, unique = true)
    private String name;

    @Column(nullable = false, name = "descripcion")
    private String description;

    @Column(name = "capacidad", nullable = false)
    private int capacity;

    @Column(name = "estado", nullable = false)
    private Boolean isActive;

    @Column(name = "tipo", nullable = false)
    @Enumerated(EnumType.STRING)
    private ZoneType type;
}
