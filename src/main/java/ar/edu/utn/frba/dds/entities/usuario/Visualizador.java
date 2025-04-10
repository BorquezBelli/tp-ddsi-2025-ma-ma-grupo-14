package ar.edu.utn.frba.dds.entities.usuario;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;
import ar.edu.utn.frba.dds.entities.hecho.SolicitudDeEliminacion;

import java.util.Scanner;

public class Visualizador extends Rol{

    public Visualizador(Usuario usuario) {
        super(usuario);//sintaxis solo valida para constructores
    }

    @Override
    public void subirHecho(Hecho hecho) {
       super.subirHecho(hecho);
       usuario.setRol(new Contribuyente(usuario));
    }

    @Override
    public void solicitarEliminacion(Hecho hecho, String justificacion) {
        //TODO debemos romper y catchear error
        // en realidad primero debemos saber si una solicitud de eliminacion cuenta como pieza de informacion
        // ya que en ese caso, no deberíamos romper, si no que deberíamos subir la solicitud de informacion normalmente
        // y ademas setear el rol de contribuyente al usuario
    }
}
