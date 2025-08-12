package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ubicacion;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import lombok.Getter;

@Getter

public class CriterioUbicacion implements ICriterio {
    private final Ubicacion ubicacion;

    public CriterioUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public boolean esCumplidoPor(Hecho hecho) {
        return hecho.getUbicacion().esElMismoLugarQue(ubicacion);
    }
}