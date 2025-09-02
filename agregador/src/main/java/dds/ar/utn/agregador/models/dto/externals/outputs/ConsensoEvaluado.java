package dds.ar.utn.agregador.models.dto.externals.outputs;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ConsensoEvaluado {
    Long idHechoEnFuente;
    List<String> consensosEvaluados;

    public static ConsensoEvaluado of(Hecho hecho) {

        InformacionDeId informacionDeId = InformacionDeId.of(hecho.getId());

        List<String> consensosDeHecho = hecho.getConsensos().stream().map(Enum::toString).toList();

        return builder().idHechoEnFuente(informacionDeId.getIdDeHechoEnFuente()).consensosEvaluados(consensosDeHecho).build();
    }
}
