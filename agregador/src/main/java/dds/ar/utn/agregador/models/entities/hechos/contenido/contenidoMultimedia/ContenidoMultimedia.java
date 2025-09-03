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
    @Column(name="tipo_contenido_multimedia")
    private tipoContenidoMultimedia tipo;
    @Column(name = "path")
    private String path;

    public static ContenidoMultimedia of(tipoContenidoMultimedia tipo, String path) {
        return ContenidoMultimedia.builder().tipo(tipo).path(path).build();
    }

}
