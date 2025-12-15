package dds.ar.utn.agregador.models.entities.colecciones.consensos.impl;

import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.ICriterioConsenso;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public class CriterioMultiplesMenciones implements ICriterioConsenso {
    //no me interesa que el 2 esté hardcodeado ya que no necesito cambiarlo en tiempo de ejecucion
    @Override
    public void aplicarCriterio(Long cantidadFuentesQueContienenAlHecho, Long cantidadFuentesTotales, Hecho hecho){
        if(cantidadFuentesQueContienenAlHecho >= 2){
            hecho.agregarConsenso(Consenso.MULTIPLESMENCIONES);
        }
    };
}
