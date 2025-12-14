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
public class Hecho {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "activo")
    private Boolean activo;

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;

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

    @OneToMany(mappedBy = "hecho", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<ContenidoMultimedia> contenidoMultimedia = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_hecho", nullable = false)
    private estado estado;

    @Column(name = "modificado", nullable = false)
    private Boolean modificado;

    @Column(name = "contribuyenteId")
    private Long contribuyenteId;

    @Column(name = "pendiente_modificacion")
    private Boolean pendienteModificacion;
/*
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contribuyente_id", nullable = true)
    private Contribuyente contribuyente;*/

    public Hecho() {
        this.fechaCreacion = LocalDate.now();
        this.activo = true;
    }
}
