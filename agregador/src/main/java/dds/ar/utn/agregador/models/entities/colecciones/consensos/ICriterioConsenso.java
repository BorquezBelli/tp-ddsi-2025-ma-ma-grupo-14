package dds.ar.utn.agregador.models.entities.colecciones.consensos;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public interface ICriterioConsenso {
    void aplicarCriterio(Long cantidadFuentesQueContienenAlHecho, Long cantidadFuentesTotales, Hecho hecho);
}
