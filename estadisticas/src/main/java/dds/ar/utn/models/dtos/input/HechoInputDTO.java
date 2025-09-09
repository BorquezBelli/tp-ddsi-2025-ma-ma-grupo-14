package dds.ar.utn.models.dtos.input;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HechoInputDTO {
    String id;
    String titulo;
    String provincia;
    String categoria;
    LocalDateTime fecha_acontecimiento;
    Boolean eliminado;


}
