package dds.ar.utn.agregador.models.entities.colecciones.consensos.impl;

import dds.ar.utn.agregador.models.entities.colecciones.consensos.Consenso;
import dds.ar.utn.agregador.models.entities.colecciones.consensos.ICriterioConsenso;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public class CriterioMayoriaSimple implements ICriterioConsenso {
    @Override
    public void aplicarCriterio(int cantidadFuentesQueContienenAlHecho, int cantidadFuentesTotales, Hecho hecho){
        double mitadDeFuentes= cantidadFuentesTotales / 2.0;
        if(cantidadFuentesQueContienenAlHecho >= mitadDeFuentes){
            hecho.agregarConsenso(Consenso.MAYORIASIMPLE);
        }
    };
}
