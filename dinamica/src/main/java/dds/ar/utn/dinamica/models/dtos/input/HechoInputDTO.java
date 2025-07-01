package dds.ar.utn.dinamica.models.dtos.input;

import dds.ar.utn.dinamica.models.entities.Contribuyente;
import lombok.Data;

@Data
public class HechoInputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String tipoContenidoMultimedia;
    private String path; //cont multimedia
    private Long idContribuyente; //si es null, es anonimo
    private Boolean eliminado;
}
