package dds.ar.utn.dinamica.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "hechos")
public class Hecho extends Persistente{
    @Column(name= "titulo", nullable = false)
    private String titulo;
    @Column(name= "descripcion", columnDefinition = "TEXT")
    private String descripcion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria; //TODO modificar el service?
    @Embedded
    private Ubicacion ubicacion;
    @Column(name= "fecha_acontecimiento", nullable = false)
    private LocalDateTime fechaAcontecimiento;
    @Column(name= "fecha_creacion", nullable = false)
    private LocalDate fechaCreacion;
    @OneToMany(mappedBy = "hecho", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<ContenidoMultimedia> contenidoMultimedia = new ArrayList<>();
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_hecho", nullable = false)
    private EstadoHecho estado;
    private Long idContribuyente; //TODO cambiarlo x contribuyente
    @Column(name = "modificado", nullable = false)
    private Boolean modificado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contribuyente_id", nullable = false)
    private Contribuyente contribuyente;
}
