package dds.ar.utn.proxy.models.dtos.output;


import lombok.Data;

import java.util.List;


@Data
public class HechoOutputDTO {

    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaAcontecimiento;
    private String fechaReporte;
    private Long id;
    private String tipoContenidoMultimedia;
    private String path;
    private String nombreDeFuente;
    private List<String> consensos;
    private String tipoDeFuente;
}
