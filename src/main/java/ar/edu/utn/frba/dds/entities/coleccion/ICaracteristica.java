package ar.edu.utn.frba.dds.entities.coleccion;

import ar.edu.utn.frba.dds.entities.hecho.Hecho;

public interface ICaracteristica {
    public boolean esCumplidaPor(Hecho unHecho);
}