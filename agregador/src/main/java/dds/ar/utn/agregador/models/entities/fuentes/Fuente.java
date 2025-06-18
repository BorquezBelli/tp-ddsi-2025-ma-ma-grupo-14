package dds.ar.utn.agregador.models.entities.fuentes;

import lombok.*;
import org.springframework.web.reactive.function.client.WebClient;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Fuente {
    private String nombre;
    private String descripcion;
    private Long id;
    private String path;
    private TipoDeFuente tipo;
    private WebClient webClient;

    public static Fuente of(Long id,String nombre, String descripcion, String path, TipoDeFuente tipo) {
        return builder()
                .id(id)
                .nombre(nombre)
                .descripcion(descripcion)
                .path(path)
                .tipo(tipo)
                .webClient(WebClient.create(path))//todo -> no se si esto esta bien
                .build();

    }
}