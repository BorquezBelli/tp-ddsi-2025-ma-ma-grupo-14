package dds.ar.utn.agregador.models.entities.hechos.contenido.contenidoMultimedia;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Embeddable
public class ContenidoMultimedia {
    @Enumerated(EnumType.STRING)
    private tipoContenidoMultimedia tipo;
    private String path;

    public static ContenidoMultimedia of(tipoContenidoMultimedia tipo, String path) {
        return ContenidoMultimedia.builder().tipo(tipo).path(path).build();
    }

}
