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
public class SolicitudOutputDTO {

    //revisado

    private String justificacion;
    private String idDeHecho;
    private Long idFuenteProxy;
    private Long idDeSolicitud;
    private String estado;
    private Boolean esSpam;

    public static SolicitudOutputDTO of(SolicitudDeEliminacion solicitud) {

        if(solicitud.getFuenteProxy() != null){
            return builder()
                    .justificacion(solicitud.getJustificacion())
                    .idDeHecho(solicitud.getIdDeHecho())
                    .idDeSolicitud(solicitud.getId())
                    .idFuenteProxy(solicitud.getFuenteProxy().getId())
                    .estado(solicitud.getEstado().toString())
                    .esSpam(solicitud.getEsSpam())
                    .build();
        }

        return builder()
                .justificacion(solicitud.getJustificacion())
                .idDeHecho(solicitud.getIdDeHecho())
                .idDeSolicitud(solicitud.getId())
                .idFuenteProxy(null)
                .estado(solicitud.getEstado().toString())
                .esSpam(solicitud.getEsSpam())
                .build();
    }
}
