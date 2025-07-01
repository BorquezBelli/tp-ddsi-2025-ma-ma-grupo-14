package dds.ar.utn.agregador.models.entities.colecciones.consensos.impl;

import dds.ar.utn.agregador.models.entities.colecciones.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.ICriterioConsenso;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public class CriterioMultiplesMenciones implements ICriterioConsenso {
    int minimoNumeroMenciones = 2;
    @Override
    public void aplicarCriterio(int cantidadFuentesQueContienenAlHecho, int cantidadFuentesTotales, Hecho hecho){
        if(cantidadFuentesQueContienenAlHecho >= minimoNumeroMenciones){
            hecho.agregarConsenso(Consenso.MULTIPLESMENCIONES);
        }
    };
}
