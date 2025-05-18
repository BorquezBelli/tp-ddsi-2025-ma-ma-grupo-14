package dds.ar.utn.agregador.models.entities.hechos.datos.contenido;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Categoria {
    private String nombre; //este es el nombre normalizado
    public static Categoria of(String nombre,Long id) {
        return Categoria.builder().nombre(nombre).build();
    }
}
