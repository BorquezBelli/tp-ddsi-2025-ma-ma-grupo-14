package dds.ar.utn.agregador.models.dto.inputs.condicionesTipoInputs;

import dds.ar.utn.agregador.models.dto.inputs.ICondicionInputDTO;
import lombok.Data;

@Data
public class CondicionIntervaloDeTiempoInputDTO implements ICondicionInputDTO {
    private String fechaBase;
    private String fechaFinal;
}
