package ar.edu.utn.frba.dds.entities.usuario.rol;

import ar.edu.utn.frba.dds.entities.usuario.Contribuyente;
import ar.edu.utn.frba.dds.entities.usuario.Visualizador;

public class RolFactory {

    public static Visualizador createVisualizador(){
        return new Visualizador();
    }

    public static Contribuyente createContribuyente(){
        return new Contribuyente();
    }
}
