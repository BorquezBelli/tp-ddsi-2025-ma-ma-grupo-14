package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;

public abstract class Rol {//es abstracta aunque no tenga metodos abstractos, esto es porque, por logica del diseño, nunca deberemos instanciar un Rol

    protected Usuario usuario;

    public Rol(Usuario usuario) {
        this.usuario = usuario;
    }

    public void subirHecho(Hecho hecho){
        //todo: subir un hecho
    }
    public void solicitarEliminacion(Hecho hecho){
        //todo: solicitar la eliminacion de un hecho
    }
}
