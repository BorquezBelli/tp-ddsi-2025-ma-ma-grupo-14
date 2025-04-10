package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;

public class Contribuyente extends Rol {

    public Contribuyente(Usuario usuario) {
        super(usuario); //sintaxis solo valida para constructores
    }

    @Override
    public void subirHecho(Hecho hecho) {
        super.subirHecho(hecho);
    }

    @Override
    public void solicitarEliminacion(Hecho hecho, String justificacion) {
        super.solicitarEliminacion(hecho,justificacion);
    }
}
