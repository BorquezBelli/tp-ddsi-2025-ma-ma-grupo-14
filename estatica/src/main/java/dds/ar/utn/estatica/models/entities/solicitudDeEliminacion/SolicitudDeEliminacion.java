package dds.ar.utn.estatica.models.entities.solicitudDeEliminacion;

import dds.ar.utn.estatica.models.entities.Hecho;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Objects;

public class SolicitudDeEliminacion {
    @Getter @Setter private Long solicitudId;
    @Getter private String justificacion;
    @Getter private Hecho hecho;

    @Getter LocalDateTime fechaYHoraDeCreacion;
    @Getter private LocalDateTime fechaYHoraDeEvaluacion = null;
    @Getter private String nombreDeEvaluador = null;
    private static Integer longMinCaracteres=500;
    @Getter @Setter EstadoDeSolicitud estado;
    public SolicitudDeEliminacion(Hecho hecho, String justificacion) { //no queremos dejar crear solicitudes de menos de 500 caracteres
        if(!this.validarJustificacion(justificacion))
            throw new JustificacionInvalidaException("La justificacion debe ser de al menos " + longMinCaracteres + " caracteres");
        this.justificacion = justificacion;
        this.hecho = hecho;
        this.fechaYHoraDeCreacion = LocalDateTime.now();
        this.estado = EstadoDeSolicitud.PENDIENTE;
    }

    private boolean validarJustificacion(String justificacion) {
        return justificacion!=null && justificacion.length()>=longMinCaracteres;
    }

    public boolean serEvaluada(Boolean fueAceptada,String nombreDeEvaluador){
        this.fechaYHoraDeEvaluacion = LocalDateTime.now(); //tiene mas sentido que se pase la fecha now y no por parametros, pero nosotros para las pruebas lo hacemos asi
        this.nombreDeEvaluador = nombreDeEvaluador;

        if (Objects.requireNonNull(this.estado) == EstadoDeSolicitud.PENDIENTE) {
            if (!hecho.getEliminado()) {
                if(fueAceptada){
                    hecho.setEliminado(true); //SI FUE ACEPTADA, LO MARCA COMO ELIMINADO, SI NO, SOBREESCRIBE UN FALSE
                    this.setEstado(EstadoDeSolicitud.ACEPTADA);
                }else{
                    this.setEstado(EstadoDeSolicitud.RECHAZADA);
                }
            }
        }

        return fueAceptada;
    }

    public void modificarLongMinDeCaracteres(Integer longitudNueva){
        this.longMinCaracteres = longitudNueva;
    }

}
