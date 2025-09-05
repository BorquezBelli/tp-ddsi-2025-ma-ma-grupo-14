package dds.ar.utn.agregador.models.dto.inputs;

import lombok.Data;

@Data
public class SolicitudInputDTO {
    private String justificacion;
    private String idDeHecho;
    private Long idFuenteProxy;
}
