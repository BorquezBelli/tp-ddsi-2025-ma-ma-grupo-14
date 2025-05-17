package dds.ar.utn.proxy.models.dtos.external.APIDesastresNaturales;

import lombok.Data;

@Data
public class DesastresNaturalesAPIHechoDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha_hecho;
}
