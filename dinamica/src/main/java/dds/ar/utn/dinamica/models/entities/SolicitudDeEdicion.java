package dds.ar.utn.dinamica.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "solicitudesDeEdicion")
public class SolicitudDeEdicion {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "hecho_id", referencedColumnName = "id")
    private Hecho hecho;

    @OneToOne
    @JoinColumn(name = "edicion_id", referencedColumnName = "id")
    private EdicionDeHecho edicion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_solicitud", nullable = false)
    private estado estado;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name= "admin_evaluador")
    private String adminEvaluador;

    @Column(name = "fecha_evaluacion")
    private LocalDateTime fechaEvaluacion;

    @Column(name = "consideracion_de_Admin")
    private String consideracionDeAdmin;
}
