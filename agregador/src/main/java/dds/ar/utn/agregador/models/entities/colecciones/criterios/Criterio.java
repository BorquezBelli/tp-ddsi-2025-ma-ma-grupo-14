package dds.ar.utn.agregador.models.entities.colecciones.criterios;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.*;

@Entity @Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Criterio {
    @Column(name = "id")
    private Long id;
    public abstract boolean esCumplidoPor(Hecho unHecho);
}
