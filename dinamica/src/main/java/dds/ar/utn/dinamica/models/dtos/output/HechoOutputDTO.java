package dds.ar.utn.dinamica.models.dtos.output;

import dds.ar.utn.dinamica.models.dtos.MultimediaDTO;
import dds.ar.utn.dinamica.models.entities.EstadoHecho;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class HechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private LocalDate fechaCreacion;
    private LocalDateTime fechaUltimoCambio;
    private List<MultimediaDTO> contenidoMultimedia;
    private EstadoHecho estado;
    private Long idContribuyente;
    private String provincia;
    private String municipio;
    private String ciudad;
    private Boolean esModificable;
}