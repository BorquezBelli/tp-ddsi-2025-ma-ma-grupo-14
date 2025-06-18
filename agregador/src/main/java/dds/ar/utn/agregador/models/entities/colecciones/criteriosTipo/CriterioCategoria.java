package dds.ar.utn.agregador.models.entities.colecciones.criteriosTipo;

import dds.ar.utn.agregador.models.entities.hechos.Hecho;
import dds.ar.utn.agregador.models.entities.colecciones.ICriterio;
import dds.ar.utn.agregador.models.entities.hechos.contenido.Categoria;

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
