package dds.ar.utn.agregador.models.entities.solicitudes;

import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SolicitudDeEliminacion {
    @Getter private String justificacion;
    @Getter private Hecho hecho;
    @Setter @Getter private Long id;

    @Getter LocalDateTime fechaYHoraDeCreacion;
    private LocalDateTime fechaYHoraDeEvaluacion = null;
    private String nombreDeEvaluador = null;

    @Getter @Setter EstadoDeSolicitud estado;

    public static SolicitudDeEliminacion of(Hecho hecho, String justificacion, Long id){
        return builder().hecho(hecho).id(id).justificacion(justificacion).fechaYHoraDeCreacion(LocalDateTime.now()).estado(EstadoDeSolicitud.PENDIENTE).build();
    }

    public boolean evaluarSolicitud(Boolean fueAceptada,String nombreDeEvaluador){//no se si el nombre esta bien pero me parece mejor que serEvaluada
        this.fechaYHoraDeEvaluacion = LocalDateTime.now(); //tiene mas sentido que se pase la fecha now y no por parametros, pero nosotros para las pruebas lo hacemos asi
        this.nombreDeEvaluador = nombreDeEvaluador;

        if (fueAceptada){
            hecho.setEliminado(true);
            this.setEstado(EstadoDeSolicitud.ACEPTADA);
        }else{
            this.setEstado(EstadoDeSolicitud.RECHAZADA);
        }
        //el servicio evalua

        return fueAceptada;
    }

}
