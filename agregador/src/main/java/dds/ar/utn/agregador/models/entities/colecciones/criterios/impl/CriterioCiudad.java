package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;


@Entity
@Table(name="criterios_ciudad")
public class CriterioCiudad {
    private final String claveCiudad;

    public CriterioCiudad(String claveCiudad) {
        this.claveCiudad = claveCiudad;
    }
    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getCiudad().esLaMismaCiudadQue(this.claveCiudad);
    }
}
