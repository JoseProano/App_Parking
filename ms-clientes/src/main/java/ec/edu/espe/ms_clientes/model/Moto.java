package ec.edu.espe.ms_clientes.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "moto")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@SuperBuilder
@Data
public class Moto extends Vehiculo {

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoMoto tipo;

    @Column(nullable = false)
    private Boolean tieneCasco;

}
