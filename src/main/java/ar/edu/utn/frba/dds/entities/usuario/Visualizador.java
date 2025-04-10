package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;

public class Visualizador implements IRol{

    private final Usuario usuario;

    public Visualizador(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public void subirHecho(Hecho hecho) {
        //TODO subir un hecho al sistema
        usuario.setRol(new Contribuyente(usuario)); // Cambia el estado
    }

    @Override
    public void solicitarEliminacion(Hecho hecho) {
        //TODO debemos romper y catchear error
        // en realidad primero debemos saber si una solicitud de eliminacion cuenta como pieza de informacion
        // ya que en ese caso, no deberíamos romper, si no que deberíamos subir la solicitud de informacion normalmente
        // y ademas setear el rol de contribuyente al usuario
    }
}
