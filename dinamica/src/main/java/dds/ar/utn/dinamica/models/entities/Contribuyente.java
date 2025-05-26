package dds.ar.utn.dinamica.models.entities;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Period;

@Setter @Getter
public class Contribuyente {
    private Long id;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;

    public Integer getEdad() {
        if (fechaNacimiento == null) {
            throw new IllegalStateException("La fecha de nacimiento no está inicializada.");
        }
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

}
