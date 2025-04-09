package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;

import ar.edu.utn.frba.dds.entities.Hecho.Hecho;

public class CaracteristicaTitulo implements ICaracteristica {
    String titulo;

    public boolean cumpleCaracteristica(Hecho unHecho){
        //return this.titulo.equalsIgnoreCase(unHecho.titulo);
    }
}
