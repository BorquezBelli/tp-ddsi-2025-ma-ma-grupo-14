package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;


import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.origenes.Origen;
import lombok.Getter;

@Getter
public class CriterioOrigen implements ICriterio {

    private final Origen origen;

    public CriterioOrigen(Origen origen) {
        this.origen = origen;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getOrigen().equals(origen);
    }
}