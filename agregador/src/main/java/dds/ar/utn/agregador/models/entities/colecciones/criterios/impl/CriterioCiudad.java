package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Ciudad;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name="criterios_ciudad")
public class CriterioCiudad {

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Ciudad ciudad;

    public CriterioCiudad(Ciudad ciudad) {
        this.ciudad  = ciudad;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getCiudad().equals(ciudad);
    }
}
