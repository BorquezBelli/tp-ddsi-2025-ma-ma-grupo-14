package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="criterios_municipio")
public class CriterioMunicipio {
    private final String claveMunicipio;

    public CriterioMunicipio(String claveMunicipio) {
        this.claveMunicipio = claveMunicipio;
    }
    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getMunicipio().esElMismoMunicipioQue(this.claveMunicipio);
    }
}
