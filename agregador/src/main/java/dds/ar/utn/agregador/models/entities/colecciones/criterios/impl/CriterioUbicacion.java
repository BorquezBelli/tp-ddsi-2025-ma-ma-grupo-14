package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Coordenada;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter

@Entity
@Table(name="criterios_ubicacion")
public class CriterioUbicacion extends Criterio {

    @Embedded
    private final Coordenada coordenada;

    public CriterioUbicacion(Coordenada coordenada) {
        this.coordenada = coordenada;
    }

    @Override
    public boolean esCumplidoPor(Hecho hecho) {
        return hecho.getCoordenada().equals(coordenada);
    }
}