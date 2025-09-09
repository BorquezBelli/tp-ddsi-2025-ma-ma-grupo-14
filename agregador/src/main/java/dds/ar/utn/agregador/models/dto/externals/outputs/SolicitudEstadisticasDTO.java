package dds.ar.utn.agregador.models.dto.externals.outputs;

import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudEstadisticasDTO {

    Long id;
    Boolean esSpam;

    public static SolicitudEstadisticasDTO of(SolicitudDeEliminacion solicitud) {
        return builder()
                .id(solicitud.getId())
                .esSpam(solicitud.getEsSpam())
                .build();
    }
}
