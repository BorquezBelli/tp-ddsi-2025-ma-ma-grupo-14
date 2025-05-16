package dds.ar.utn.agregador.models.dto.externals.inputs;

import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import lombok.Data;

import java.util.List;

@Data
public class ListaDeHechosInputDTO {
    private List<IHechoInputDTOExternal> hechos;
}
