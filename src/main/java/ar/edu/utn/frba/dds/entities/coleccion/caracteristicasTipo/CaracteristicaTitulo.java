package ar.edu.utn.frba.dds.entities.coleccion.caracteristicasTipo;

import ar.edu.utn.frba.dds.entities.coleccion.ICaracteristica;

import ar.edu.utn.frba.dds.entities.Hecho.Hecho;

import lombok.Getter;

@Getter

public class CaracteristicaTitulo implements ICaracteristica {
    String titulo;

    @Override
    public boolean esCumplidaPor(Hecho unHecho){
        return this.titulo.equalsIgnoreCase(unHecho.getTitulo());
    }
}
