package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.solicitudes.SolicitudDeEliminacion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class MostrarSolicitudOutputDTO {
    private String idDeHecho;
    private Long idFuenteProxy;
    private Long idDeSolicitud;
    private String estado;

    public static MostrarSolicitudOutputDTO of(SolicitudDeEliminacion solicitud) {

        if(solicitud.getFuenteProxy() != null){
            return builder()
                    .idDeHecho(solicitud.getIdDeHecho())
                    .idFuenteProxy(solicitud.getFuenteProxy().getId())
                    .idDeSolicitud(solicitud.getId())
                    .estado(solicitud.getEstado().toString())
                    .build();
        }

        return builder()
                .idDeHecho(solicitud.getIdDeHecho())
                .idFuenteProxy(null)
                .idDeSolicitud(solicitud.getId())
                .estado(solicitud.getEstado().toString())
                .build();


    }
}
