package dds.ar.utn.proxy.models.dtos.external.servicioExternos;

import lombok.Data;

@Data
public class HechoServiciosExternosDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha_hecho;
    private String tipoContenidoMultimedia;
    private String path;

}
