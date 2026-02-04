package ec.edu.espe.ms_clientes.model;

import java.time.LocalDate;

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
@Table(name = "persona_natural")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
public class PersonaNatural extends Persona {

    @Column(nullable = false)
    private String apellido;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Genero genero;

    @Column(nullable = false)
    private LocalDate fechaNacimiento;

    @Column(nullable = false)
    private String estadoCivil;

    @Override
    public Boolean validarIdentificacion() {
        if (getIdentificacion() == null || getIdentificacion().length() != 10) {
            return false;
        }

        try {
            // Verificar que todos sean dígitos
            int[] digitos = new int[10];
            for (int i = 0; i < 10; i++) {
                digitos[i] = Integer.parseInt(String.valueOf(getIdentificacion().charAt(i)));
            }

            // Verificar que los dos primeros dígitos estén entre 01 y 24 (provincias)
            int provincia = digitos[0] * 10 + digitos[1];
            if (provincia < 1 || provincia > 24) {
                return false;
            }

            // Verificar el tercer dígito (debe ser menor a 6 para persona natural)
            if (digitos[2] >= 6) {
                return false;
            }

            // Algoritmo de validación del dígito verificador
            int suma = 0;
            int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
            
            for (int i = 0; i < 9; i++) {
                int valor = digitos[i] * coeficientes[i];
                if (valor > 9) {
                    valor -= 9;
                }
                suma += valor;
            }

            int digitoVerificador = 10 - (suma % 10);
            if (digitoVerificador == 10) {
                digitoVerificador = 0;
            }

            return digitoVerificador == digitos[9];
        } catch (NumberFormatException e) {
            return false;
        }
    }

}
