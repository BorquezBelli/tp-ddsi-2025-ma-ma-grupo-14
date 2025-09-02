package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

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
