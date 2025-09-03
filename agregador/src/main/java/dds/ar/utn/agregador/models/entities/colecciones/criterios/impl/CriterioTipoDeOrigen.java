package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;


import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.TipoDeOrigen;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;


@Getter
@Entity
@Table(name="criterios_tipo_de_origen")
public class CriterioTipoDeOrigen extends Criterio {

    private final TipoDeOrigen tipoDeOrigen;

    public CriterioTipoDeOrigen(TipoDeOrigen origen) {
        this.tipoDeOrigen = origen;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getTipoDeOrigen() == tipoDeOrigen;
    }
}