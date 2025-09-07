package dds.ar.utn.models.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor

@Setter
@Getter

@Entity
@Table(name = "hechos")
public class Hecho {

    @Id
    private String id;

    @Column(name = "titulo", nullable = false)
    private String titulo;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "provincia_clave", nullable = false)
    private Provincia provincia;

    @ManyToOne(fetch =  FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "categoria_clave", nullable = false)
    private Categoria categoria;

    @Column(name = "fecha_acontecimiento", nullable = false)
    private LocalDateTime fecha_acontecimiento;

    @Column(name = "eliminado")
    private boolean eliminado;

    public static Hecho of(String id, String titulo, Provincia provincia, Categoria categoria, LocalDateTime fecha_acontecimiento, Boolean eliminado) {
        return Hecho.builder()
                .id(id)
                .titulo(titulo)
                .provincia(provincia)
                .categoria(categoria)
                .fecha_acontecimiento(fecha_acontecimiento)
                .eliminado(eliminado)
                .build();
    }
}
