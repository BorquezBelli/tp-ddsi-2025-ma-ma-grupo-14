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
public class ColeccionOutputDTO {

    private String titulo;
    private String descripcion;
    private String handle;

    public static ColeccionOutputDTO of(Coleccion coleccion) {
        return builder()
                .titulo(coleccion.getTitulo())
                .descripcion(coleccion.getDescripcion())
                .handle(coleccion.getHandle())
                .build();
    }


}
