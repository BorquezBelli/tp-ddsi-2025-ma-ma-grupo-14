package dds.ar.utn.proxy.models.entities;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Coleccion {
    private String titulo;
    private String descripcion;
    private String handle;

    public static Coleccion of(String titulo, String descripcion, String handle){
        return builder().titulo(titulo).descripcion(descripcion).handle(handle).build();
    }
}
