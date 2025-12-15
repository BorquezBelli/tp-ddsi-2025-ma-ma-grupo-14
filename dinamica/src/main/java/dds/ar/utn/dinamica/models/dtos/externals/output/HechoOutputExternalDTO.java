package dds.ar.utn.dinamica.models.dtos.externals.output;

import dds.ar.utn.dinamica.models.dtos.MultimediaDTO;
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
    private String fechaReporte; //fecha de creacion
    private List<MultimediaDTO> contenidoMultimediaDTOExternalList;
    private String tipoDeOrigen;
    private Long contribuyente;
    private String provincia;
    private String municipio;
    private String ciudad;
}
