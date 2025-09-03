package dds.ar.utn.proxy.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "categorias")
public class Categoria {
    @Id
    @Column(name = "nombre_normalizado", nullable = false)
    private String nombre_normalizado;

    @Column(name = "nombre_desnormalizado")
    private String nombre_desnormalizado;

    public static Categoria of(String nombre_normalizado, String nombre_desnormalizado){
        return Categoria.builder().
                nombre_normalizado(nombre_normalizado).
                nombre_desnormalizado(nombre_desnormalizado).
                build();
    }
}
