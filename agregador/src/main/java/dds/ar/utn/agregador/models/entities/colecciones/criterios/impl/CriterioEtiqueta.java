package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Etiqueta;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("etiqueta")
public class CriterioEtiqueta extends Criterio {

    @Embedded()
    private Etiqueta etiqueta;

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getEtiquetas().stream().anyMatch(unaEtiqueta -> unaEtiqueta.equals(etiqueta));
    }

    @Override
    public String getQueryParamValue() {
        return this.etiqueta.getNombre();
    }

    @Override
    public String getQueryParamName() {
        return "etiqueta";
    }
}