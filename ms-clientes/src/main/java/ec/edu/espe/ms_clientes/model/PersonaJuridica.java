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
@Table(name = "persona_juridica")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
public class PersonaJuridica extends Persona {

    @Column(unique = true, nullable = false)
    private String razonSocial;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ActividadEconomica actividadEconomica;

    @Column(nullable = false)
    private String representanteLegal;

    @Column(nullable = false)
    private LocalDate fechaConstitucion;

    @Override
    public Boolean validarIdentificacion() {
        // Validar RUC: debe tener 13 dígitos, terminar en 001 y los primeros 10 dígitos deben ser una cédula válida
        if (getIdentificacion() == null || getIdentificacion().length() != 13) {
            return false;
        }

        try {
            // Verificar que termine en 001
            String ultimosTres = getIdentificacion().substring(10, 13);
            if (!ultimosTres.equals("001")) {
                return false;
            }

            // Validar que los primeros 10 dígitos sean una cédula válida
            String cedula = getIdentificacion().substring(0, 10);
            return validarCedulaEcuatoriana(cedula);
        } catch (Exception e) {
            return false;
        }
    }

    private Boolean validarCedulaEcuatoriana(String cedula) {
        if (cedula == null || cedula.length() != 10) {
            return false;
        }

        try {
            int[] digitos = new int[10];
            for (int i = 0; i < 10; i++) {
                digitos[i] = Integer.parseInt(String.valueOf(cedula.charAt(i)));
            }

            int provincia = digitos[0] * 10 + digitos[1];
            if (provincia < 1 || provincia > 24) {
                return false;
            }

            if (digitos[2] >= 6) {
                return false;
            }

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
