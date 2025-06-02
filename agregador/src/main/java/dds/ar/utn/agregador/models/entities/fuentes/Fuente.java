package dds.ar.utn.agregador.models.entities.fuentes;

import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.origen.Origen;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class Fuente {
    @Setter private Long IdFuente;
    private Origen origen;

    public static Fuente of(Origen origen) {
        return builder().origen(origen).build();
    }
}