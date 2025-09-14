package dds.ar.utn.models.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Builder
@AllArgsConstructor
@NoArgsConstructor

@Getter
@Setter

@Entity
@Table(name = "colecciones")
public class Coleccion {

    @Id
    private String id;

    @Column(name = "titulo", nullable = false)
    private String titulo;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "coleccion_hecho",
            joinColumns = @JoinColumn(name = "coleccion_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "hecho_id", referencedColumnName = "id")
    )
    private Set<Hecho> hechos;

    @Column(name = "eliminada", nullable = false)
    private Boolean eliminada;

    public static Coleccion of(String id, String titulo, Boolean eliminada) {
        return Coleccion.builder()
                .id(id)
                .titulo(titulo)
                .hechos(new HashSet<>())
                .eliminada(eliminada)
                .build();
    }
}
