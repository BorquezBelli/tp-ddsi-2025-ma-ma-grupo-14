package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.hechos.metaDatos.IDTransformer;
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

    public static SolicitudOutputDTO of(SolicitudDeEliminacion solicitud) {
        return builder()
                .justificacion(solicitud.getJustificacion())
                .idAlfanumerico(IDTransformer.transformID(solicitud.getIdHecho()))
                .idSolicitud(solicitud.getId())
                .build();
    }
}
