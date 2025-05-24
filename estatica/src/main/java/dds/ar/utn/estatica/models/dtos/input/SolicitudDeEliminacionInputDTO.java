package dds.ar.utn.estatica.models.dtos.input;

import lombok.Data;

@Data
public class SolicitudDeEliminacionInputDTO {
    private Long solicitudId;
    private String justificacion;
    private Long hechoId;
    private String fechaYHoraDeCreacion;
    private String fechaYHoraDeEvaluacion = null;
    private String nombreDeEvaluador = null;
    private Integer longMinCaracteres=500;
    private String estado;
}
