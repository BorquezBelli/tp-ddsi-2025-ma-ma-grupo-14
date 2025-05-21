package dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido;

import dds.ar.utn.agregador.models.dto.inputs.HechoInputDTO;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class IdHecho {
    Long id;
    Origen origen;

    public static IdHecho of(Origen origen , Long id) {
        return builder().origen(origen).id(id).build();
    }
}
