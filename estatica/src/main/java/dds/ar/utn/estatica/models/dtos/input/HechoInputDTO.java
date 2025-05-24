package dds.ar.utn.estatica.models.dtos.input;

import lombok.Data;

@Data
public class HechoInputDTO {
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha;
    private Long id;
}
