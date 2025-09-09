package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity  @DiscriminatorValue("tipo_de_origen")
public class CriterioTitulo extends Criterio {

    @Column(name = "titulo")
    private  String titulo;

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getTitulo().contains(titulo);
    }

    @Override
    public String getQueryParamValue() {
        return titulo;
    }

    @Override
    public String getQueryParamName() {
        return "titulo";
    }


}