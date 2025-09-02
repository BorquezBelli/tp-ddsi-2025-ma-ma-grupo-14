package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import lombok.Getter;

@Getter
public class CriterioDescripcion extends Criterio {
    private final String descripcion;

    public CriterioDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getDescripcion().equals(descripcion);
    }
}
