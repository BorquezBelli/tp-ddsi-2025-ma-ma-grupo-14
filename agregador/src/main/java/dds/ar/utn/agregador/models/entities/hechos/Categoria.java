package dds.ar.utn.agregador.models.entities.hechos;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Categoria {

    private String nombre;

    public static Categoria of(String nombre,Long id) {
        return Categoria.builder().nombre(nombre).build();
    }

}
