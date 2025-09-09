package dds.ar.utn.agregador.models.entities.colecciones.criterios;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import jakarta.persistence.*;

@Entity @Table(name="criterios")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="tipo")
public abstract class Criterio {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public abstract boolean esCumplidoPor(Hecho unHecho);

    public abstract String getQueryParamValue();

    public abstract String getQueryParamName();
}
