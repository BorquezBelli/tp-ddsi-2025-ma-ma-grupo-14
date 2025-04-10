package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;

public class Contribuyente implements IRol {

    private final Usuario usuario;

    public Contribuyente(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public void subirHecho(Hecho hecho) {
        //TODO subir un hecho al sistema
    }

    @Override
    public void solicitarEliminacion(Hecho hecho) {
        //TODO subir un hecho al sistema
    }
}
