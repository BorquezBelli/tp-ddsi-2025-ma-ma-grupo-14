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

    public static Etiqueta of(String nombre, String descripcion) {
        return builder().nombre(nombre).descripcion(descripcion).build();
    }

    public static Etiqueta of(String nombre) {
        return builder().nombre(nombre).build();
    }

    public boolean esLaMismaEtiquetaQue(Etiqueta etiqueta){return this.getNombre().equals(etiqueta.getNombre());}
}
