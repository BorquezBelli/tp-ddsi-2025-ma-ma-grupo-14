package dds.ar.utn.agregador.models.entities.colecciones.consensos.impl;

import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.ICriterioConsenso;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import java.util.Objects;

public class CriterioAbsoluto implements ICriterioConsenso {
    @Override
    public void aplicarCriterio(Long cantidadFuentesQueContienenAlHecho, Long cantidadFuentesTotales, Hecho hecho){
        if(Objects.equals(cantidadFuentesQueContienenAlHecho, cantidadFuentesTotales)){
            hecho.agregarConsenso(Consenso.ABSOLUTA);
        }
    };
}
