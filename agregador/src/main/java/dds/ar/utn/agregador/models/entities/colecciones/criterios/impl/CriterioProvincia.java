package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public class CriterioProvincia {
    private final String claveProvincia;

    public CriterioProvincia(String claveProvincia) {
        this.claveProvincia = claveProvincia;
    }
    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getProvincia().esLaMismaProvinciaQue(this.claveProvincia);
    }
}
