package dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido;

import lombok.*;

@Getter
@Setter

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Etiqueta {
    private String nombre;
    private String descripcion;
    private Long id;

    public static Etiqueta of(String nombre, String descripcion, Long id) {
        return builder().nombre(nombre).descripcion(descripcion).id(id).build();
    }

    public static Etiqueta of(String nombre, Long id) {
        return builder().nombre(nombre).id(id).build();
    }


    public boolean esLaMismaEtiquetaQue(Etiqueta etiqueta){
        return id.longValue() == etiqueta.getId().longValue();
    }
}