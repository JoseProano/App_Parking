package ec.edu.espe.ms_clientes.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "auto_familiar")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@SuperBuilder
@Data
public class AutoFamiliar extends Vehiculo {

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoAuto tipo;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoCombustible combustible;

    @Column(nullable = false)
    private Integer puertas;

    @Column(nullable = false)
    private Integer capacidadMaletero; // en litros

    @Column(nullable = false)
    private Integer ocupantes;

}
