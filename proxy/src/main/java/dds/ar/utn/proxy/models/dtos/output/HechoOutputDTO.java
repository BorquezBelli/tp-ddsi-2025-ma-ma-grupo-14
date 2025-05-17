package dds.ar.utn.proxy.models.dtos.output;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private LocalDateTime fecha;
}
