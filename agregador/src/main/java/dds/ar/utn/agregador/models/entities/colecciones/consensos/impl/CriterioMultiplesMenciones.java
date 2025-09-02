package dds.ar.utn.agregador.models.entities.colecciones.consensos.impl;

import dds.ar.utn.agregador.models.entities.colecciones.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.ICriterioConsenso;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public class CriterioMultiplesMenciones implements ICriterioConsenso {
    @Override
    public void aplicarCriterio(int cantidadFuentesQueContienenAlHecho, int cantidadMinimaNecesaria, Hecho hecho){
        if(cantidadFuentesQueContienenAlHecho >= 2){
            hecho.agregarConsenso(Consenso.MULTIPLESMENCIONES);
        }
    };
}
