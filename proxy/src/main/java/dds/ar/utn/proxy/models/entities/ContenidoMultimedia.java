package dds.ar.utn.proxy.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Embeddable
public class ContenidoMultimedia {
    @Column(name = "tipo")
    String tipo;

    @Column(name = "path")
    String path;

    public static ContenidoMultimedia of(String tipo, String path) {
        return ContenidoMultimedia.builder().tipo(tipo).path(path).build();
    }
}
