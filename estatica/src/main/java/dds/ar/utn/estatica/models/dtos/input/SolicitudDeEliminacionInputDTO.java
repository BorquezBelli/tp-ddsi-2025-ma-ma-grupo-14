package dds.ar.utn.estatica.models.dtos.input;

import dds.ar.utn.estatica.models.entities.Hecho;
import dds.ar.utn.estatica.models.entities.solicitudDeEliminacion.EstadoDeSolicitud;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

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
