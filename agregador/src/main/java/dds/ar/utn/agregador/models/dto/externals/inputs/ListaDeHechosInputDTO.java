package dds.ar.utn.agregador.models.dto.externals.inputs;

import lombok.Data;

import java.util.List;

@Data
public class ListaDeHechosInputDTO {
    private List<HechoInputDTOExternal> hechos;
}
