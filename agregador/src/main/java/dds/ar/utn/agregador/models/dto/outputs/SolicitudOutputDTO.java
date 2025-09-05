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
    private String justificacion;
    private String idDeHecho;
    private Long idFuenteProxy;
    private Long idDeSolicitud;
    private String estado;
    //todo faltan mas datos

    public static SolicitudOutputDTO of(SolicitudDeEliminacion solicitud) {
        return builder()
                .justificacion(solicitud.getJustificacion())
                .idDeHecho(solicitud.getIdDeHecho())
                .idDeSolicitud(solicitud.getId())
                .idFuenteProxy(solicitud.getFuenteProxy().getId())
                .estado(solicitud.getEstado().toString())
                .build();
    }
}
