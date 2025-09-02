package dds.ar.utn.agregador.models.entities.colecciones.criterios;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public abstract class Criterio {
    public abstract boolean esCumplidoPor(Hecho unHecho);
}
