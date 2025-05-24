package dds.ar.utn.estatica.models.dtos.output;

import lombok.Data;

@Data
public class HechoOutputDTO {
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha;
    private Long id;
    private String tipoContenidoMultimedia;
    private String path;
    private char origen = 'e';
}
