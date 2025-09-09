package dds.ar.utn.dinamica.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Period;

@Setter @Getter
@Entity
@Table(name = "contribuyente")
public class Contribuyente extends Persistente{
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "apellido")
    private String apellido;
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    public Integer getEdad() {
        if (fechaNacimiento == null) {
            throw new IllegalStateException("La fecha de nacimiento no está inicializada.");
        }
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

}
