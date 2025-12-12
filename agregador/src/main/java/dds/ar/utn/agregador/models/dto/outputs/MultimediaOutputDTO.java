package dds.ar.utn.agregador.models.dto.outputs;

import dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia.ContenidoMultimedia;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//Revisado

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class MultimediaOutputDTO {
    private String tipo;
    private String path;

    public static MultimediaOutputDTO of(ContenidoMultimedia  contenidoMultimedia) {
        return builder().tipo(contenidoMultimedia.getTipo().toString()).path(contenidoMultimedia.getPath()).build();
    }
}
