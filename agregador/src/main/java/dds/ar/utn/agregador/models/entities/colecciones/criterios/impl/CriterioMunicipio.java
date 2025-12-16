package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Municipio;
import jakarta.persistence.*;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("municipio")
public class CriterioMunicipio extends Criterio {

    @ManyToOne
    @JoinColumn(name = "municipio_id", referencedColumnName = "clave")
    private Municipio municipio;

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        if(unHecho.getMunicipio() != null){
            return unHecho.getMunicipio().equals(this.municipio);
        }
        return false;
    }

    @Override
    public String getQueryParamValue() {
        return municipio.getNombre();
    }

    @Override
    public String getQueryParamName() {
        return "municipio";
    }
}
