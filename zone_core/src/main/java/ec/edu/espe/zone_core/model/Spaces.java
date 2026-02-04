package ec.edu.espe.zone_core.model;

import jakarta.persistence.*;
import jakarta.persistence.ManyToOne;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "espacios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Spaces {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "codigo", nullable = false, length = 10, unique = true)
    private String code;

    @Column(name = "estado", nullable = false)
    @Enumerated(EnumType.STRING)
    private SpacesStatus status; 

    @Column(name = "reservado")
    private Boolean isReserved;

    @Column(name = "orden")
    private Integer priority;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_zona")
    private Zone zone;
}
