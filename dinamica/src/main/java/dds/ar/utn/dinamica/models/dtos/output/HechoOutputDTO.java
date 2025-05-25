package dds.ar.utn.dinamica.models.dtos.output;

import lombok.Data;

@Data
public class HechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha;
    private String tipoContenidoMultimedia;
    private String path;
    private Character origen = 'e';
}