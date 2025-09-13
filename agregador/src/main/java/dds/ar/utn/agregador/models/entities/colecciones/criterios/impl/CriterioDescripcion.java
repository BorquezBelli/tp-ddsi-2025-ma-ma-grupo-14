package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;


@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("categoria")
public class CriterioDescripcion extends Criterio {

    @Column(name = "descripcion")
    private String descripcion;

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getDescripcion().contains(this.descripcion);
    }

    @Override
    public String getQueryParamValue() {
        return descripcion;
    }

    @Override
    public String getQueryParamName() {
        return "descripcion";
    }
}
