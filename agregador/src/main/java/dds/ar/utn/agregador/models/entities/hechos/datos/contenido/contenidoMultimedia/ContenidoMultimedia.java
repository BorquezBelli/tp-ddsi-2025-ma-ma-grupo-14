package dds.ar.utn.agregador.models.entities.hechos.datos.contenido.contenidoMultimedia;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContenidoMultimedia {
    private tipoContenidoMultimedia tipo;
    private String path;

    public static ContenidoMultimedia of(tipoContenidoMultimedia tipo, String path) {
        return ContenidoMultimedia.builder().tipo(tipo).path(path).build();
    }

}
