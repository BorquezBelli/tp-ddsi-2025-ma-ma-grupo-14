package dds.ar.utn.agregador.models.entities.hechos;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter

@AllArgsConstructor
@NoArgsConstructor
@Builder

@Embeddable
public class Etiqueta {

    @Column(name = "nombre")
    private String nombre;

    public static Etiqueta of(String nombre) {
        return builder().nombre(nombre).build();
    }

    public boolean esLaMismaEtiquetaQue(Etiqueta etiqueta){return this.getNombre().equals(etiqueta.getNombre());}
}
