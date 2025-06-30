package dds.ar.utn.agregador.models.entities.colecciones.criterios.impl;

import dds.ar.utn.agregador.models.entities.colecciones.criterios.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;
import lombok.Getter;

@Getter
public class CriterioCategoria  implements ICriterio {
    private final Categoria categoria;

    public CriterioCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean esCumplidoPor(Hecho unHecho) {
        return unHecho.getCategoria().getNombre().equals(categoria.getNombre());
    }
}
