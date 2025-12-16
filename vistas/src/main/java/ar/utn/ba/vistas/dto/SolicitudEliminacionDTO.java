package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudEliminacionDTO {
    private String justificacion;
    private String idDeHecho;
    private Long idFuenteProxy;
    private Long idDeSolicitud;
    private String estado;
    private Boolean esSpam;
}
