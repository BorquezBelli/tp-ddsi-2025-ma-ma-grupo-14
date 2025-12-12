package ar.utn.ba.vistas.dto;

import lombok.Data;

@Data
public class SolicitudMultimediaDTO {
    private Long id;
    private String tipo;
    private String path;
    private String nombre;
    private Long idHecho;
    private Long idSolicitudDeEdicion;
}
