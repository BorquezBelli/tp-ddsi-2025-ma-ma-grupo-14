package dds.ar.utn.dinamica.models.dtos.output;

import lombok.Data;

@Data
public class MultimediaDTO {
    private Long id;
    private String tipoContenido;
    private String path;
    private String nombre;
    private Long idHecho;
}
