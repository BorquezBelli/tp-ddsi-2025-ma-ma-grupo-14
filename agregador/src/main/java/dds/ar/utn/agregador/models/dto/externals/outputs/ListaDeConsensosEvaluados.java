package dds.ar.utn.agregador.models.dto.externals.outputs;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
@AllArgsConstructor
@Data
public class ListaDeConsensosEvaluados {
    private List<ConsensoEvaluado> hechos;
}
