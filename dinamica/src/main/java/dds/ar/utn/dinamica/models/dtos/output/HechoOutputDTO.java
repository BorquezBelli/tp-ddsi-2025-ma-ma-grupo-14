package dds.ar.utn.dinamica.models.dtos.output;

import dds.ar.utn.dinamica.models.entities.EstadoHecho;
import lombok.Data;

import java.time.LocalDate;

@Data
public class HechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private LocalDate fechaCreacion;
    private LocalDate fechaUltimoCambio;
    private String tipoContenidoMultimedia;
    private String path;
    private EstadoHecho estado;
    private Long idContribuyente;
}