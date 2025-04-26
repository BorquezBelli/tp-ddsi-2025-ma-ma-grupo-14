package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;



import ar.edu.utn.frba.dds.entities.coleccion.ICondicion;
import ar.edu.utn.frba.dds.entities.hecho.Hecho;

import lombok.Getter;

@Getter

public class CondicionTitulo implements ICondicion {
    String titulo;

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return unHecho.getTitulo().equalsIgnoreCase(titulo);
    }

    public CondicionTitulo(String titulo) {
        this.titulo = titulo;
    }
}
