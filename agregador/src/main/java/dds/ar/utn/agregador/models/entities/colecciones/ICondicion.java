package dds.ar.utn.agregador.models.entities.colecciones;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public interface ICondicion {
    public boolean esCumplidaPor(Hecho unHecho);
}