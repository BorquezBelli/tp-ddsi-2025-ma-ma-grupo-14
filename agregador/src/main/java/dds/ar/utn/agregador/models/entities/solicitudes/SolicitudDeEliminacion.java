package dds.ar.utn.agregador.models.entities.solicitudes;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.metaDatos.contenido.IdHecho;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SolicitudDeEliminacion {
    @Getter private String justificacion;
    @Getter private IdHecho idHecho;
    @Setter @Getter private Long id;

    @Getter LocalDateTime fechaYHoraDeCreacion;
    private LocalDateTime fechaYHoraDeEvaluacion = null;
    private String nombreDeEvaluador = null;

    @Getter @Setter EstadoDeSolicitud estado;

    public static SolicitudDeEliminacion of(IdHecho idHecho, String justificacion){
        return builder().idHecho(idHecho).justificacion(justificacion).fechaYHoraDeCreacion(LocalDateTime.now()).estado(EstadoDeSolicitud.PENDIENTE).build();
    }

    public boolean evaluarSolicitud(Boolean fueAceptada,String nombreDeEvaluador){//no se si el nombre esta bien pero me parece mejor que serEvaluada
        this.fechaYHoraDeEvaluacion = LocalDateTime.now(); //tiene mas sentido que se pase la fecha now y no por parametros, pero nosotros para las pruebas lo hacemos asi
        this.nombreDeEvaluador = nombreDeEvaluador;

        if (fueAceptada){
            //hecho.setEliminado(true); no es responsabilidad de la solicitud de eliminacion marcar al hecho como eliminado, si no del service de hechos
            this.setEstado(EstadoDeSolicitud.ACEPTADA);
        }else{
            this.setEstado(EstadoDeSolicitud.RECHAZADA);
        }

        return fueAceptada;
    }

}
