package dds.ar.utn.agregador.models.entities.hechos;

import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Categoria {

    private String nombre;

    private Long id;

    public static Categoria of(String nombre,Long id) {
        return Categoria.builder().nombre(nombre).id(id).build();
    }

}
