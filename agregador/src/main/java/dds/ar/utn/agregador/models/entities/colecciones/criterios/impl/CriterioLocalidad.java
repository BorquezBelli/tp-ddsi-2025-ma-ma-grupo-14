package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Localidad;
import jakarta.persistence.*;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("localidad")
public class CriterioLocalidad extends Criterio {

    @ManyToOne
    @JoinColumn(name = "localidad_id")
    private Localidad localidad;

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getLocalidad().equals(localidad);
    }

    @Override
    public String getQueryParamValue() {
        return localidad.getNombre();
    }

    @Override
    public String getQueryParamName() {
        return "localidad";
    }
}
