package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class SolicitudOutputDTO {
    private String justificacion;
    private String idAlfanumerico;
    private Long idSolicitud;

    public static SolicitudOutputDTO of(SolicitudDeEliminacion solicitud, Hecho hecho) {
        //todo
        return builder().build();
    }
}
