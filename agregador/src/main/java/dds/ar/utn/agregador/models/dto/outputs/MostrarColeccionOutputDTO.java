package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.colecciones.Coleccion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class MostrarColeccionOutputDTO {
    private String id;
    private String titulo;
    private String descripcion;
    private Long idFuenteProxy;

    public static MostrarColeccionOutputDTO of(Coleccion coleccion) {
        return builder()
            .id(coleccion.getId())
            .titulo(coleccion.getTitulo())
            .descripcion(coleccion.getDescripcion())
            .idFuenteProxy(coleccion.getFuenteProxyDeOrigen().getId()) //sera nulo para las fuentes de nuestro metamappa
            .build();
    }
}
