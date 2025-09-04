package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter

@Entity
@Table(name="criterios_ciudad")
public class CriterioDescripcion extends Criterio {

    @Column(name = "descripcion")
    private final String descripcion;

    public CriterioDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getDescripcion().contains(descripcion);
    }
}
