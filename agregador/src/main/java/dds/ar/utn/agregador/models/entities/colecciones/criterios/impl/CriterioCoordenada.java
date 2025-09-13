package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Coordenada;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("tipo_de_origen")
public class CriterioCoordenada extends Criterio {

    @Embedded
    private Coordenada coordenada;

    @Override
    public boolean esCumplidoPor(Hecho hecho) {
        return hecho.getCoordenada().equals(coordenada);
    }

    @Override
    public String getQueryParamValue() {
        return String.format("(%f,%f)",coordenada.getLatitud(),coordenada.getLongitud());
    }

    @Override
    public String getQueryParamName() {
        return "coordenada";
    }
}