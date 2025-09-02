package dds.ar.utn.agregador.models.entities.solicitudes;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter @Getter
public class SolicitudDeEliminacion {
    private Long id;
    private String justificacion;
    private String idDeHecho;
    private LocalDateTime fechaYHoraDeCreacion;
    private LocalDateTime fechaYHoraDeEvaluacion = null;
    private String nombreDeEvaluador = null;
    private EstadoDeSolicitud estado;

    public static SolicitudDeEliminacion of(String idHecho, String justificacion){
        return builder()
                .idDeHecho(idHecho)
                .justificacion(justificacion)
                .fechaYHoraDeCreacion(LocalDateTime.now())
                .estado(EstadoDeSolicitud.PENDIENTE)
                .build();
    }

    public boolean evaluarSolicitud(Boolean fueAceptada,String nombreDeEvaluador){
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