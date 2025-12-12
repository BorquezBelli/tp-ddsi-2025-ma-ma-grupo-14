package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HechoReducidoDTO {

    //revisado

    private String id;
    private String titulo;
    private String descripcion;
    private Double latitud;
    private Double longitud;

    public static HechoReducidoDTO of(Hecho hecho) {
        return builder()
                .id(hecho != null && hecho.getId() != null ? hecho.getId() : null)
                .titulo(hecho != null && hecho.getTitulo() != null ? hecho.getTitulo() : null)
                .descripcion(hecho != null && hecho.getDescripcion() != null ? hecho.getDescripcion() : null)
                .latitud(hecho != null && hecho.getCoordenada() != null && hecho.getCoordenada().getLatitud() != null
                        ? hecho.getCoordenada().getLatitud() : null)
                .longitud(hecho != null && hecho.getCoordenada() != null && hecho.getCoordenada().getLongitud() != null
                        ? hecho.getCoordenada().getLongitud() : null)
                .build();
    }
}
