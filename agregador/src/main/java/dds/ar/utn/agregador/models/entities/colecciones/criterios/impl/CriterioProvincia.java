package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Provincia;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="criterios_provincia")
public class CriterioProvincia {

    @Column(name = "provincia")
    private final Provincia provincia;

    public CriterioProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho){
        return unHecho.getProvincia().equals(provincia);
    }
}
