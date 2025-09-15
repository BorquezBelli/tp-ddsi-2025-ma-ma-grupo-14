package dds.ar.utn.proxy.models.entities;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class SolicitudDeEliminacion {
    private String justificacion;
    private String idHecho;

    public static SolicitudDeEliminacion of(String justificacion, String idHecho){
        return builder().justificacion(justificacion).idHecho(idHecho).build();
    }
}
