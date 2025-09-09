package dds.ar.utn.dinamica.models.dtos.externals.output;

import lombok.Data;

import java.util.List;

@Data
public class HechoOutputExternalDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaAcontecimiento;
    private String fechaReporte; //es la fecha de creacion
    private String tipoContenidoMultimedia;
    private String path;
    private String tipoDeOrigen;
    private String contribuyente;
    private String provincia;
    private String municipio;
    private String ciudad;
}
