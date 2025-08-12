package dds.ar.utn.agregador.models.dto.inputs;

import lombok.Data;


@Data
public class HechoInputDTO {
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha;
    private String tipoContenidoMultimedia;
    private String path;
    private String nombreAdminsitrador;
}
