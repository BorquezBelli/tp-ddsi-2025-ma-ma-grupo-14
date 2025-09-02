package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public class CriterioCiudad {
    private final String claveCiudad;

    public CriterioProvincia(String claveCiudad) {
        this.claveCiudad = claveCiudad;
    }
    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getCiudad().esLaMismaCiudadQue(this.claveCiudad);
    }
}
