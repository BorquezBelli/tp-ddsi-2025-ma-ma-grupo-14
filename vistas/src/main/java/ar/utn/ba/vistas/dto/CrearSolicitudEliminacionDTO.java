package ar.utn.ba.vistas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CrearSolicitudEliminacionDTO {
    private String justificacion;
    private String idDeHecho;
    private String idFuenteProxy;
}
