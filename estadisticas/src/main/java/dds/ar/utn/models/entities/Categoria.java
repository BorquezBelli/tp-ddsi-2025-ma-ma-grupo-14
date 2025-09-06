package dds.ar.utn.models.entities;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor

@Getter
@Setter

@Entity
@Table(name = "categorias")
public class Categoria {
    @Id
    private String clave;

    @Column(name="nombre",nullable = false)
    private String nombre;

    public static Categoria of(String clave, String nombre) {
        return Categoria.builder()
                .clave(clave)
                .nombre(nombre)
                .build();
    }
}