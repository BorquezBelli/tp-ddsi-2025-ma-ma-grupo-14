package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;


import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.TipoDeOrigen;
import jakarta.persistence.*;
import lombok.*;


@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("tipo_de_origen")
public class CriterioTipoDeOrigen extends Criterio {

    @Enumerated(EnumType.STRING)
    @Column(name="tipo_de_origen", nullable = false)
    private TipoDeOrigen tipoDeOrigen;

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        if(unHecho.getTipoDeOrigen() != null){
            return unHecho.getTipoDeOrigen().equals(tipoDeOrigen) ;
        }
        return false;
    }

    @Override
    public String getQueryParamValue() {
        return tipoDeOrigen.toString();
    }

    @Override
    public String getQueryParamName() {
        return "tipo_de_origen";
    }
}