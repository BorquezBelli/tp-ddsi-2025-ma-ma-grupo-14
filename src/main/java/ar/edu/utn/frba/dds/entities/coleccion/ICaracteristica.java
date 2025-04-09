package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.Hecho.Hecho;

public interface ICaracteristica {
    public boolean cumpleCaracteristica(Hecho unHecho);
}