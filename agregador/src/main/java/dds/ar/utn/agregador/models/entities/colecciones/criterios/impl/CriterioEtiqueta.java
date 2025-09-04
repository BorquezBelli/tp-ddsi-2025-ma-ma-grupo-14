package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter

@Entity
@Table(name="criterios_etiqueta")
public class CriterioEtiqueta extends Criterio {

    public CriterioEtiqueta(Etiqueta unaEtiqueta) {
        this.etiqueta = unaEtiqueta;
    }

    @Embedded()
    private final Etiqueta etiqueta;

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getEtiquetas().stream().anyMatch(unaEtiqueta -> unaEtiqueta.equals(etiqueta));
    }
}