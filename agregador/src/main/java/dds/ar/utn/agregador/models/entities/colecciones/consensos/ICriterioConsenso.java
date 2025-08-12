package dds.ar.utn.agregador.models.entities.colecciones.consensos;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public interface ICriterioConsenso {
    public void aplicarCriterio(int cantidadFuentesQueContienenAlHecho, int cantidadFuentesTotales, Hecho hecho);
}
