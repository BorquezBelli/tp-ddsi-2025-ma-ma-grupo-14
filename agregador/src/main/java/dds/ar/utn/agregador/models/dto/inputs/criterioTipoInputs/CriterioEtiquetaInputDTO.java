package dds.ar.utn.agregador.models.dto.inputs.criterioTipoInputs;

import dds.ar.utn.agregador.models.dto.inputs.ICriterioInputDTO;
import lombok.Data;

@Data
public class CriterioEtiquetaInputDTO implements ICriterioInputDTO {
    private String nombreEtiqueta;
    private String descripcionEtiqueta;
}
