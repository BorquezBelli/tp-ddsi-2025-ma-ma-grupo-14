package dds.ar.utn.dinamica.models.entities;

import java.time.LocalDate;
import java.time.Period;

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
