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
    private int cantidadDeHechos;

    public static MostrarColeccionOutputDTO of(Coleccion coleccion) {

        MostrarColeccionOutputDTO dto =builder()
            .id(coleccion.getId())
            .titulo(coleccion.getTitulo())
            .descripcion(coleccion.getDescripcion())
            .cantidadDeHechos(coleccion.getHechos().size())
            .build();

        if(coleccion.getFuenteProxyDeOrigen() != null ){
            dto.setIdFuenteProxy(coleccion.getFuenteProxyDeOrigen().getId());
        }

        return dto;
    }
}
