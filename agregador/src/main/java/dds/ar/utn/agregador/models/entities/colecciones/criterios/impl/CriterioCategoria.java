package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.Criterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name="criterios_categoria")
public class CriterioCategoria  extends Criterio {

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private final Categoria categoria;

    public CriterioCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        return unHecho.getCategoria().equals(this.categoria);
    }
}
