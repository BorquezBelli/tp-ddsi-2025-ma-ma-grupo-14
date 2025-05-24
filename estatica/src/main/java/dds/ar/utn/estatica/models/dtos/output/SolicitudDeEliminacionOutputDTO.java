package dds.ar.utn.estatica.models.dtos.output;

import lombok.Data;

@Data
public class SolicitudDeEliminacionOutputDTO {
    private Long id;
    private String justificacion;
    private Long hechoId;
    private String fechaYHoraDeCreacion;
    private String fechaYHoraDeEvaluacion = null;
    private String nombreDeEvaluador = null;
    private Integer longMinCaracteres=500;
    private String estado;
}
