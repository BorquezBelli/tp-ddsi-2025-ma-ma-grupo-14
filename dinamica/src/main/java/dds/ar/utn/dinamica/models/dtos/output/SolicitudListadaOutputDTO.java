package dds.ar.utn.dinamica.models.dtos.output;

import lombok.Data;

@Data
public class SolicitudListadaOutputDTO {
    private Long id;
    private String hechoId;
    private String titulo;
    private String estado;
    private String adminEvaluador;
}