package dds.ar.utn.estatica.models.dtos.output;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data @Builder
public class HechoOutputDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fechaAcontecimiento;
    private String fechaReporte;
    private List<String> contenidoMultimediaDTOExternalList;
    private String tipoDeOrigen = "DATASET";
    private String contribuyente;
    private String provincia;
    private String municipio;
    private String ciudad;
}