package dds.ar.utn.dinamica.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "edicion_hechos")
public class EdicionDeHecho {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name= "titulo", nullable = false)
    private String titulo;

    @Column(name= "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    @Embedded
    private Ubicacion ubicacion;

    @Column(name= "fecha_acontecimiento", nullable = false)
    private LocalDateTime fechaAcontecimiento;

    @OneToMany(mappedBy = "edicionDeHecho", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<ContenidoMultimedia> contenidoMultimedia = new ArrayList<>();



}
