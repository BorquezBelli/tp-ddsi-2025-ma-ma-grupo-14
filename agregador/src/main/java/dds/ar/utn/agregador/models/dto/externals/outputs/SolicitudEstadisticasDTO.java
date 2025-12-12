package dds.ar.utn.agregador.models.dto.externals.outputs;

import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class SolicitudEstadisticasDTO {

    //revisado

    Long id;
    Boolean esSpam;

    public static SolicitudEstadisticasDTO of(SolicitudDeEliminacion solicitud) {
        return builder()
                .id(solicitud.getId())
                .esSpam(solicitud.getEsSpam())
                .build();
    }
}
