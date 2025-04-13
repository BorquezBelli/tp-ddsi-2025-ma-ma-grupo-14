package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.SolicitudDeEliminacion;

public abstract class Rol {//es abstracta aunque no tenga metodos abstractos, esto es porque, por logica del diseño, nunca deberemos instanciar un Rol

    protected Usuario usuario;

    public Rol(Usuario usuario) {
        this.usuario = usuario;
    }

    public void subirHecho(Hecho hecho){
        //todo: subir un hecho
    }
    public void solicitarEliminacion(Hecho hecho,String justificacion){
        SolicitudDeEliminacion solicitudDeEliminacion;
        try{
            solicitudDeEliminacion = new SolicitudDeEliminacion(hecho,justificacion);
            hecho.agregarSolicitudDeEliminacion(solicitudDeEliminacion);
        } catch (IllegalArgumentException  e) {
            //todo advertencia de que una justificacion debe tener al menos 500 caracteres: reintentar o cancelar
            boolean repetir=true; //queda implementacion para mas adelante, le preguntamos al usuario si quiere intentar de nuevo o no
            if(repetir)
                this.solicitarEliminacion(hecho,justificacion);
        }

    }


}
