package dds.ar.utn.dinamica.models.dtos.output;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ContribuyenteOutputDTO {
    private Long id;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
}
