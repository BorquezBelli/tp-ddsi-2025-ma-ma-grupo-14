package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;


import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.origenes.TipoDeOrigen;
import lombok.Getter;

@Getter
public class CriterioTipoDeOrigen extends Criterio {

    private final TipoDeOrigen tipoDeOrigen;

    public CriterioTipoDeOrigen(TipoDeOrigen origen) {
        this.tipoDeOrigen = origen;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getTipoDeOrigen() == tipoDeOrigen;
    }
}