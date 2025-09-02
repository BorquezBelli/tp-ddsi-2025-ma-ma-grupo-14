package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;

public class CriterioMunicipio {
    private final String claveMunicipio;

    public CriterioProvincia(String claveMunicipio) {
        this.claveMunicipio = claveMunicipio;
    }
    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getMunicipio().esElMismoMunicipioQue(this.claveMunicipio);
    }
}
