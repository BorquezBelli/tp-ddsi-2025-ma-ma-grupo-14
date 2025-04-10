package ar.edu.utn.frba.dds.entities.hecho;

import lombok.Getter;
import lombok.Setter;

public class SolicitudDeEliminacion {
    @Getter private String justificacion;
    @Getter private Hecho hecho;

    public SolicitudDeEliminacion(Hecho hecho, String justificacion) { //no queremos dejar crear solicitudes de menos de 500 caracteres
        if(!this.validarJustificacion(justificacion))
            throw new IllegalArgumentException("La justificacion debe ser de al menos 500 caracteres");
        this.justificacion = justificacion;
        this.hecho = hecho;
    }

    private boolean validarJustificacion(String justificacion) {
        return justificacion!=null && justificacion.length()>=500;
    }
}
