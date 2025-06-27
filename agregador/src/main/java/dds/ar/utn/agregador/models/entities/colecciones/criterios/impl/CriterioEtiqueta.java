package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.Getter;

@Getter
public class CriterioEtiqueta implements ICriterio {

    public CriterioEtiqueta(Etiqueta unaEtiqueta) {
        this.etiqueta = unaEtiqueta;
    }

    private final Etiqueta etiqueta;

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getEtiquetas().stream().anyMatch(unaEtiqueta -> unaEtiqueta.esLaMismaEtiquetaQue(etiqueta));
    }
}