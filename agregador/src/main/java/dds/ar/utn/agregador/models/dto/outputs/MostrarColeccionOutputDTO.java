package dds.ar.utn.agregador.models.dto.outputs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class MostrarColeccionOutputDTO {
    private String titulo;
    private String descripcion;

    public static MostrarColeccionOutputDTO of(String titulo, String descripcion) {
        return builder()
            .titulo(titulo)
            .descripcion(descripcion)
            .build();
    }
}
