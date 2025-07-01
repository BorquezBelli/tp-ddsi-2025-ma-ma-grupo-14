package dds.ar.utn.dinamica.models.dtos.externals.output;

import lombok.Data;

import java.util.List;

@Data
public class HechoOutputExternalDTO {
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaAcontecimiento;
    private String fechaReporte; //fecha de creacion
    private Long idDeHechoEnFuente;
    private String tipoContenidoMultimedia;
    private String path;
    private String nombreDeOrigen;
    private List<String> consensos;
    private String tipoDeOrigen;
}
