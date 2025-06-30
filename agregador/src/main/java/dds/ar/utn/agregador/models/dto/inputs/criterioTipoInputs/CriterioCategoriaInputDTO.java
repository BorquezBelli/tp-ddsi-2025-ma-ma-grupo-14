package dds.ar.utn.agregador.models.dto.inputs.criterioTipoInputs;

import dds.ar.utn.agregador.models.dto.inputs.ICriterioInputDTO;
import lombok.Data;

@Data
public class CriterioCategoriaInputDTO implements ICriterioInputDTO {
    private String nombreCategoria;
}