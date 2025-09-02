package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Coordenada;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import lombok.Getter;

@Getter

public class CriterioUbicacion extends Criterio {
    private final Coordenada coordenada;

    public CriterioUbicacion(Coordenada coordenada) {
        this.coordenada = coordenada;
    }

    @Override
    public boolean esCumplidoPor(Hecho hecho) {
        return hecho.getCoordenada().esElMismoLugarQue(coordenada);
    }
}