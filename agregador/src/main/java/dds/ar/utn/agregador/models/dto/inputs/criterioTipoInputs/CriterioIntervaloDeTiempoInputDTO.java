package dds.ar.utn.agregador.models.dto.inputs.criterioTipoInputs;

import dds.ar.utn.agregador.models.dto.inputs.ICriterioInputDTO;
import lombok.Data;

@Data
public class CriterioIntervaloDeTiempoInputDTO implements ICriterioInputDTO {
    private String fechaBase;
    private String fechaFinal;
}
