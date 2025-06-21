package dds.ar.utn.agregador.models.dto.inputs.criterioTipoInputs;

import dds.ar.utn.agregador.models.dto.inputs.ICriterioInputDTO;
import lombok.Data;

@Data
public class CriterioOrigenInputDTO implements ICriterioInputDTO {
    private String nombreOrigen;
    private String idOrigen;
}
