package dds.ar.utn.agregador.models.entities.hechos.contenido;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id @Column(name = "clave")
    private String clave;
    @Column(name="nombre",nullable = false)
    private String nombre;

    public static Categoria of(String clave, String nombre) {
        return Categoria.builder().clave(clave).nombre(nombre).build();
    }
}
