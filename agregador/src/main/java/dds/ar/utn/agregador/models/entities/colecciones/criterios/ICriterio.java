package dds.ar.utn.agregador.models.entities.colecciones.criterios;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public interface ICriterio {
    public boolean esCumplidoPor(Hecho unHecho);
}
