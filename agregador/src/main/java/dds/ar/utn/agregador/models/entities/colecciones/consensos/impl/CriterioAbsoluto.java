package dds.ar.utn.agregador.models.entities.colecciones.consensos.impl;

import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.ICriterioConsenso;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public class CriterioAbsoluto implements ICriterioConsenso {
    @Override
    public void aplicarCriterio(int cantidadFuentesQueContienenAlHecho, int cantidadFuentesTotales, Hecho hecho){
        if(cantidadFuentesQueContienenAlHecho == cantidadFuentesTotales){
            hecho.agregarConsenso(Consenso.ABSOLUTA);
        }
    };
}
