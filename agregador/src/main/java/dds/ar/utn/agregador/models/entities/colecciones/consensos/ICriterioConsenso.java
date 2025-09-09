package dds.ar.utn.agregador.models.entities.colecciones.consensos;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public interface ICriterioConsenso {
    void aplicarCriterio(int cantidadFuentesQueContienenAlHecho, int cantidadMinimaNecesaria, Hecho hecho);
}
