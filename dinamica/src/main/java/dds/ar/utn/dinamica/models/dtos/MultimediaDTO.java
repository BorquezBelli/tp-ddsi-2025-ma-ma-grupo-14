package dds.ar.utn.dinamica.models.dtos;

import lombok.Data;

@Data
public class MultimediaDTO {
    private Long id;
    private String tipo;
    private String path;
    private String nombre;
    private Long idHecho;
    private Long idSolicitudDeEdicion;
}
