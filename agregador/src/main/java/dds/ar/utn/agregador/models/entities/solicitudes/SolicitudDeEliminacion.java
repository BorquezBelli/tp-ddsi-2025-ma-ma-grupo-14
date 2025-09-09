package dds.ar.utn.agregador.models.entities.solicitudes;

import dds.ar.utn.agregador.models.entities.fuentes.Fuente;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter @Getter

@Entity
@Table(name="solicitudes")
public class SolicitudDeEliminacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "justificacion", columnDefinition = "TEXT")
    private String justificacion;

    @Column(name = "id_hecho", nullable = false)
    private String idDeHecho; //todo consultar: falsa foreign key

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaYHoraDeCreacion;

    @Column(name = "fecha_evaluacion")
    private LocalDateTime fechaYHoraDeEvaluacion = null;

    @Column(name = "evaluador")
    private String nombreDeEvaluador = null;

    @Enumerated(EnumType.STRING)
    @Column(name="estado",nullable = false)
    private EstadoDeSolicitud estado;

    @Column(name="es_spam")
    private Boolean esSpam;

    @ManyToOne
    @JoinColumn(name = "fuente_proxy_id")
    private Fuente fuenteProxy;

    public static SolicitudDeEliminacion of(String idHecho, String justificacion){
        return builder()
                .idDeHecho(idHecho)
                .justificacion(justificacion)
                .fechaYHoraDeCreacion(LocalDateTime.now())
                .estado(EstadoDeSolicitud.PENDIENTE)
                .build();
    }

    public Boolean evaluarSolicitud(Boolean fueAceptada,String nombreDeEvaluador){
        this.fechaYHoraDeEvaluacion = LocalDateTime.now();
        this.nombreDeEvaluador = nombreDeEvaluador;

        if (fueAceptada){
            this.setEstado(EstadoDeSolicitud.ACEPTADA);
        }else{
            this.setEstado(EstadoDeSolicitud.RECHAZADA);
        }

        return fueAceptada;
    }
}