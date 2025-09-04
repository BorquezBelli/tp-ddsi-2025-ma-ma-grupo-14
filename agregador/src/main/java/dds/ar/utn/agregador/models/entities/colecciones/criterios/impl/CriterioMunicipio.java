package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Municipio;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="criterios_municipio")
public class CriterioMunicipio {

    @Column(name = "municipio")
    private final Municipio municipio;

    public CriterioMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }
    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getMunicipio().equals(this.municipio);
    }
}
